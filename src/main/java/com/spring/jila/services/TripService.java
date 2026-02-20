package com.spring.jila.services;

import com.spring.jila.dtos.requests.TripRequest;
import com.spring.jila.dtos.responses.TripResponse;
import com.spring.jila.models.ride.*;
import com.spring.jila.repositories.RideRequestRepository;
import com.spring.jila.repositories.RideRequestStatusRepository;
import com.spring.jila.repositories.TripRepository;
import com.spring.jila.repositories.TripStatusRepository;
import com.spring.jila.utilities.helpers.TripHelper;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Service
public class TripService {

    private final TripRepository tripRepository;
    private final TripHelper tripHelper;
    private final RideRequestRepository rideRequestRepository;
    private final TripStatusRepository tripStatusRepository;
    private final SimpMessagingTemplate messagingTemplate;
    private final ApplicationEventPublisher applicationEventPublisher;

    // Constants for distance conversion
    private static final double KM_TO_METRES = 1000.0;
    private static final double DISTANCE_DECREMENT_KM = 5.0; // 5 km per interval
    private static final double DISTANCE_DECREMENT_METRES = DISTANCE_DECREMENT_KM * KM_TO_METRES;
    private final RideRequestStatusRepository rideRequestStatusRepository;

    public TripService(TripRepository tripRepository, TripHelper tripHelper, RideRequestRepository rideRequestRepository, TripStatusRepository tripStatusRepository, SimpMessagingTemplate messagingTemplate, ApplicationEventPublisher applicationEventPublisher, RideRequestStatusRepository rideRequestStatusRepository) {
        this.tripRepository = tripRepository;
        this.tripHelper = tripHelper;
        this.rideRequestRepository = rideRequestRepository;
        this.tripStatusRepository = tripStatusRepository;
        this.messagingTemplate = messagingTemplate;
        this.applicationEventPublisher = applicationEventPublisher;
        this.rideRequestStatusRepository = rideRequestStatusRepository;
    }

    private final ScheduledExecutorService executor =
            Executors.newSingleThreadScheduledExecutor(r -> {
                Thread t = new Thread(r, "Trip-Simulator");
                t.setDaemon(false);
                return t;
            });

    public void simulateTripProgress(Trip trip) {
        messagingTemplate.convertAndSend(
                "/topic/trip/" + trip.getId(), (Object) tripHelper.toResponse(trip)
        );

        executor.scheduleAtFixedRate(() -> {
            try {
                Trip currentTrip = tripRepository.findById(trip.getId()).orElseThrow();
                RideRequest rideRequest = rideRequestRepository.findByTrip(currentTrip).orElseThrow(null);

                if (currentTrip.getDistance() <= 0) {
                    currentTrip.setTripStatus(
                            tripStatusRepository.findByTripStatus(ETripStatus.COMPLETED)
                                    .orElseThrow()
                    );
                    rideRequest.setRideRequestStatus(rideRequestStatusRepository.findByRideRequestStatus(ERideRequestStatus.COMPLETED).orElseThrow(null));
                    rideRequestRepository.save(rideRequest);
                    tripRepository.save(currentTrip);

                    Map<String, Object> completionUpdate = new HashMap<>();
                    completionUpdate.put("id", currentTrip.getId());
                    completionUpdate.put("distance", currentTrip.getDistance());
                    completionUpdate.put("tripStatus", ETripStatus.COMPLETED.name());
                    completionUpdate.put("fareTotal", currentTrip.getFareTotal());

                    messagingTemplate.convertAndSend(
                            "/topic/trip/" + trip.getId(),
                            (Object) completionUpdate
                    );
                    return;
                }

                // Convert distance from km to metres, decrement by 5km, then convert back to km
                double distanceInMetres = currentTrip.getDistance() * 1000.0;
                double newDistanceInMetres = Math.max(distanceInMetres - 5000.0, 0);
                double newDistance = newDistanceInMetres / 1000.0;
                currentTrip.setDistance(newDistance);
                tripRepository.save(currentTrip);

                Map<String, Object> update = new HashMap<>();
                update.put("id", currentTrip.getId());
                update.put("distance", currentTrip.getDistance());
                update.put("tripStatus", currentTrip.getTripStatus().getTripStatus().name());
                update.put("fareTotal", currentTrip.getFareTotal());
                messagingTemplate.convertAndSend(
                        "/topic/trip/" + trip.getId(),
                        (Object) update
                );


            } catch (Exception e) {
                System.err.println("❌ Error in trip progress simulation: " + e.getMessage());
                e.printStackTrace();
            }

        }, 2, 2, TimeUnit.SECONDS);
    }


    @Transactional
    public TripResponse createTrip(TripRequest tripRequest) {

        RideRequest rideRequest = rideRequestRepository.findByIdForUpdate(tripRequest.getRideRequestId()).orElseThrow(() -> new RuntimeException("Ride request not found"));

        TripStatus inProgressStatus = tripStatusRepository.findByTripStatus(ETripStatus.ACCEPTED).orElseThrow(null);

        TripStatus requestedStatus = tripStatusRepository.findByTripStatus(ETripStatus.REQUESTED).orElseThrow(null);

        if (rideRequest.getRideRequestStatus().getRideRequestStatus() != ERideRequestStatus.AVAILABLE) {
            throw new RuntimeException("Ride is already taken");
        }

        boolean hasActiveTrip = tripRepository.existsByDriverIdAndTripStatusIn(tripRequest.getDriverId(), List.of(inProgressStatus, requestedStatus));

        if (hasActiveTrip) {
            throw new RuntimeException("Driver already has active trip");
        }

        Trip tripRequestEntity = tripHelper.toEntity(tripRequest);
        tripRequestEntity.setTripStatus(tripStatusRepository.findByTripStatus(ETripStatus.ACCEPTED).orElseThrow(null));

        Trip trip = tripRepository.save(tripRequestEntity);
        simulateTripProgress(trip);
        TripResponse tripResponse = tripHelper.toResponse(trip);
        applicationEventPublisher.publishEvent(tripResponse);
        return tripResponse;
    }

    public List<TripResponse> getAllTrips() {
        return tripRepository.findAll().stream().map(tripHelper::toResponse).toList();
    }

    public TripResponse getTripById(Long id) {
        return tripHelper.toResponse(tripRepository.findById(id).orElseThrow(null));
    }

    public void deleteTripById(Long id) {
        tripRepository.deleteById(id);
    }

    public boolean markTripAsCompleted(Long id) {
        Optional<List<Trip>> OptionalTrips = tripRepository.findByDriverId(id);
        if (OptionalTrips.isPresent()) {
            List<Trip> trips = OptionalTrips.get();
            for (Trip trip : trips) {
                trip.setTripStatus(tripStatusRepository.findByTripStatus(ETripStatus.COMPLETED).orElseThrow(null));
            }
            tripRepository.saveAll(trips);
            return true;
        }
        return false;
    }

    public TripResponse updateTripById(TripRequest tripRequest) {
        Optional<Trip> trip = tripRepository.findById(tripRequest.getId());
        if (trip.isPresent()) {
            Trip existingTrip = trip.get();
            Trip updatedTrip = tripHelper.toUpdate(tripRequest, existingTrip);
            Trip savedTrip = tripRepository.save(updatedTrip);
            return tripHelper.toResponse(savedTrip);
        }
        return null;
    }

}
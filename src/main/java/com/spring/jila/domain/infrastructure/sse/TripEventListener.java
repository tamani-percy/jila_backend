package com.spring.jila.domain.infrastructure.sse;

import com.spring.jila.dtos.responses.TripResponse;
import com.spring.jila.models.ride.RideRequest;
import com.spring.jila.models.ride.Trip;
import com.spring.jila.repositories.RideRequestRepository;
import com.spring.jila.repositories.TripRepository;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.Optional;

@Component
public class TripEventListener {

    private final SimpMessagingTemplate messagingTemplate;
    private final TripRepository tripRepository;
    private final RideRequestRepository rideRequestRepository;

    public TripEventListener(SimpMessagingTemplate messagingTemplate, TripRepository tripRepository, RideRequestRepository rideRequestRepository) {
        this.messagingTemplate = messagingTemplate;
        this.tripRepository = tripRepository;
        this.rideRequestRepository = rideRequestRepository;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleTripCreatedForDriver(TripResponse tripResponse) {

        messagingTemplate.convertAndSend(
                "/topic/trip/" + tripResponse.getId(),
                tripResponse
        );
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleTripCreatedForRider(TripResponse tripResponse) {
        Optional<Trip> optionalTrip = tripRepository.findByRideRequestRiderId(tripResponse.getRideRequestId());
        if (optionalTrip.isPresent()) {
            Trip trip = optionalTrip.get();
            RideRequest optionalRideRequest = rideRequestRepository.findByTrip(trip).orElseThrow(null);
            messagingTemplate.convertAndSend(
                    "/topic/trip/ride-request/" + optionalRideRequest.getId(),
                    tripResponse
            );
        }

    }
}

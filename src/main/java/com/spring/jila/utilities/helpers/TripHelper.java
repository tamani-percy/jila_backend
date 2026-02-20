package com.spring.jila.utilities.helpers;

import com.spring.jila.dtos.requests.TripRequest;
import com.spring.jila.dtos.responses.TripResponse;
import com.spring.jila.models.ride.ETripStatus;
import com.spring.jila.models.ride.RideRequest;
import com.spring.jila.models.ride.Trip;
import com.spring.jila.repositories.DriverRepository;
import com.spring.jila.repositories.RideRequestRepository;
import com.spring.jila.repositories.TripStatusRepository;
import com.spring.jila.repositories.VehicleRepository;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class TripHelper {

    private final TripStatusRepository tripStatusRepository;
    private final DriverRepository driverRepository;
    private final RideRequestRepository rideRequestRepository;
    private final VehicleRepository vehicleRepository;
    private final DriverHelper driverHelper;
    private final VehicleHelper vehicleHelper;
    private final CoordinatesHelper coordinatesHelper;

    public TripHelper(TripStatusRepository tripStatusRepository, DriverRepository driverRepository, RideRequestRepository rideRequestRepository, VehicleRepository vehicleRepository, DriverHelper driverHelper, VehicleHelper vehicleHelper, CoordinatesHelper coordinatesHelper) {
        this.tripStatusRepository = tripStatusRepository;
        this.driverRepository = driverRepository;
        this.rideRequestRepository = rideRequestRepository;
        this.vehicleRepository = vehicleRepository;
        this.driverHelper = driverHelper;
        this.vehicleHelper = vehicleHelper;
        this.coordinatesHelper = coordinatesHelper;
    }

    public Trip toEntity(TripRequest tripRequest) {
        Trip trip = new Trip();
        RideRequest rideRequest = rideRequestRepository.findById(tripRequest.getRideRequestId()).orElseThrow(null);
        Map<String, Double> pickUpLocationLatAndLong = coordinatesHelper.getLongitudeAndLatitudeFromString(rideRequest.getPickupLocation());
        Map<String, Double> dropOffLocationLatAndLong = coordinatesHelper.getLongitudeAndLatitudeFromString(rideRequest.getDropOffLocation());
        Double distanceInKm = coordinatesHelper.calculateDistancesBetweenCoordinates(pickUpLocationLatAndLong.get("latitude"), pickUpLocationLatAndLong.get("longitude"), dropOffLocationLatAndLong.get("latitude"), dropOffLocationLatAndLong.get("longitude"));
        trip.setTripStatus(tripStatusRepository.findByTripStatus(ETripStatus.REQUESTED).orElseThrow(null));
        trip.setDistance(distanceInKm);
        trip.setDriver(driverRepository.findById(tripRequest.getDriverId()).orElseThrow(null));
        trip.setRideRequest(rideRequest);
        trip.setVehicle(vehicleRepository.findById(tripRequest.getVehicleId()).orElseThrow(null));
        trip.setFareTotal(tripRequest.getFareTotal());
        return trip;
    }

    public TripResponse toResponse(Trip trip) {
        TripResponse tripResponse = new TripResponse();
        tripResponse.setId(trip.getId());
        tripResponse.setFareTotal(trip.getFareTotal());
        tripResponse.setStartedAt(trip.getStartedAt());
        tripResponse.setTripStatus(trip.getTripStatus().getTripStatus().name());
        tripResponse.setDriver(driverHelper.toResponse(driverRepository.findDriverByTrip(trip).orElseThrow(null)));
        tripResponse.setRideRequestId(rideRequestRepository.findByTrip(trip).orElseThrow(null).getId());
        tripResponse.setDistance(trip.getDistance());
        trip.setFareTotal(trip.getFareTotal());
        tripResponse.setVehicle(vehicleHelper.toResponse(vehicleRepository.findVehicleByTrip(trip).orElseThrow(null)));
        trip.setTripStatus(tripStatusRepository.findByTripStatus(ETripStatus.valueOf(tripResponse.getTripStatus())).orElseThrow(null));
        return tripResponse;
    }

    public Trip toUpdate(TripRequest tripRequest, Trip existingTrip) {
        existingTrip.setId(tripRequest.getId());
        existingTrip.setTripStatus(tripStatusRepository.findByTripStatus(ETripStatus.REQUESTED).orElseThrow(null));
        existingTrip.setDistance(tripRequest.getDistance());
        existingTrip.setDriver(driverRepository.findById(tripRequest.getDriverId()).orElseThrow(null));
        existingTrip.setRideRequest(rideRequestRepository.findById(tripRequest.getRideRequestId()).orElseThrow(null));
        existingTrip.setVehicle(vehicleRepository.findById(tripRequest.getVehicleId()).orElseThrow(null));
        existingTrip.setFareTotal(tripRequest.getFareTotal());
        return existingTrip;
    }
}

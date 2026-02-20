package com.spring.jila.utilities.helpers;

import com.spring.jila.dtos.requests.RideRequestRequest;
import com.spring.jila.dtos.responses.RideRequestResponse;
import com.spring.jila.models.ride.ERideRequestStatus;
import com.spring.jila.models.ride.RideRequest;
import com.spring.jila.repositories.RideRequestStatusRepository;
import com.spring.jila.repositories.RiderRepository;
import com.spring.jila.repositories.TripRepository;
import org.springframework.stereotype.Component;

@Component
public class RideRequestHelper {
    private final RiderRepository riderRepository;
    private final RideRequestStatusRepository rideRequestStatusRepository;
    private final TripRepository tripRepository;
    private final RiderHelper riderHelper;
    private final TripHelper tripHelper;

    public RideRequestHelper(RiderRepository riderRepository, RideRequestStatusRepository rideRequestStatusRepository, TripRepository tripRepository, RiderHelper riderHelper, TripHelper tripHelper) {
        this.riderRepository = riderRepository;
        this.rideRequestStatusRepository = rideRequestStatusRepository;
        this.tripRepository = tripRepository;
        this.riderHelper = riderHelper;
        this.tripHelper = tripHelper;
    }

    public RideRequest toEntity(RideRequestRequest rideRequestRequest) {
        RideRequest rideRequest = new RideRequest();
        rideRequest.setPickupLocation(rideRequestRequest.getPickupLocation());
        rideRequest.setDropOffLocation(rideRequestRequest.getDropOffLocation());
        rideRequest.setRider(riderRepository.findById(rideRequestRequest.getRiderId()).orElseThrow(null));
        rideRequest.setRideRequestStatus(rideRequestStatusRepository.findByRideRequestStatus(ERideRequestStatus.AVAILABLE).orElseThrow(null));
        return rideRequest;
    }

    public RideRequestResponse toResponse(RideRequest rideRequest) {
        RideRequestResponse rideRequestResponse = new RideRequestResponse();
        rideRequestResponse.setId(rideRequest.getId());
        rideRequestResponse.setRideRequestStatus(rideRequest.getRideRequestStatus().getRideRequestStatus().name());
        rideRequestResponse.setPickupLocation(rideRequest.getPickupLocation());
        rideRequestResponse.setDropOffLocation(rideRequest.getDropOffLocation());
        rideRequestResponse.setRequestedAt(rideRequest.getRequestedAt());
        rideRequestResponse.setRider(riderHelper.toResponse(riderRepository.findById(rideRequest.getRider().getId()).orElseThrow(null)));
        if (rideRequest.getTrip() != null) {
            rideRequestResponse.setTrip(tripHelper.toResponse(tripRepository.findById(rideRequest.getTrip().getId()).orElseThrow(null)));
        }
        return rideRequestResponse;
    }

    public RideRequest toUpdate(RideRequestRequest rideRequestRequest, RideRequest existingRideRequest) {
        existingRideRequest.setPickupLocation(rideRequestRequest.getPickupLocation());
        existingRideRequest.setDropOffLocation(rideRequestRequest.getDropOffLocation());
        existingRideRequest.setRideRequestStatus(rideRequestStatusRepository.findByRideRequestStatus(ERideRequestStatus.valueOf(rideRequestRequest.getRideRequestStatus())).orElseThrow(null));
        return existingRideRequest;
    }
}

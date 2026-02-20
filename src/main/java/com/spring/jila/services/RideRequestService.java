package com.spring.jila.services;

import com.spring.jila.dtos.requests.RideRequestRequest;
import com.spring.jila.dtos.responses.RideRequestResponse;
import com.spring.jila.models.ride.ERideRequestStatus;
import com.spring.jila.models.ride.RideRequest;
import com.spring.jila.models.ride.RideRequestStatus;
import com.spring.jila.repositories.RideRequestRepository;
import com.spring.jila.repositories.RideRequestStatusRepository;
import com.spring.jila.utilities.helpers.RideRequestHelper;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class RideRequestService {

    private final RideRequestRepository rideRequestRepository;
    private final RideRequestHelper rideRequestHelper;
    private final ApplicationEventPublisher applicationEventPublisher;
    private final RideRequestStatusRepository rideRequestStatusRepository;

    public RideRequestService(RideRequestRepository rideRequestRepository, RideRequestHelper rideRequestHelper, ApplicationEventPublisher applicationEventPublisher, RideRequestStatusRepository rideRequestStatusRepository) {
        this.rideRequestRepository = rideRequestRepository;
        this.rideRequestHelper = rideRequestHelper;
        this.applicationEventPublisher = applicationEventPublisher;
        this.rideRequestStatusRepository = rideRequestStatusRepository;
    }

    @Transactional
    public RideRequestResponse createRideRequest(RideRequestRequest rideRequestRequest) {
        if (!rideRequestRepository.existsByRiderIdAndRideRequestStatus(rideRequestRequest.getRiderId(), rideRequestStatusRepository.findByRideRequestStatus(ERideRequestStatus.AVAILABLE).orElseThrow(null))) {
            RideRequest rideRequest = rideRequestRepository.save(rideRequestHelper.toEntity(rideRequestRequest));
            RideRequestResponse rideRequestResponse = rideRequestHelper.toResponse(rideRequest);
            applicationEventPublisher.publishEvent(rideRequestResponse);
            return rideRequestResponse;
        }
        throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "User already has a ride request. Either cancel or complete current one"
        );
    }

    public List<RideRequestResponse> getAllRideRequests() {
        return rideRequestRepository.findAll().stream().map(rideRequestHelper::toResponse).toList();
    }

    public List<RideRequestResponse> getRideRequestsByStatusAndRider(String rideRequestStatusRequest, Long riderId) {
        RideRequestStatus rideRequestStatus = rideRequestStatusRepository.findByRideRequestStatus(ERideRequestStatus.valueOf(rideRequestStatusRequest)).orElseThrow(null);
        return rideRequestRepository.findByRideRequestStatusAndRiderId(rideRequestStatus, riderId).stream().filter(ride -> ride.getRideRequestStatus() == rideRequestStatus).map(rideRequestHelper::toResponse).toList();
    }

    public List<RideRequestResponse> getRideRequestsByRider(Long riderId) {
        return rideRequestRepository.findAllByRiderId(riderId).orElseThrow(null).stream().map(rideRequestHelper::toResponse).toList();
    }

    public RideRequestResponse getRideRequestById(Long id) {
        return rideRequestHelper.toResponse(rideRequestRepository.findById(id).orElseThrow(null));
    }

    public void deleteRideRequest(Long id) {
        rideRequestRepository.deleteById(id);
    }

    public RideRequestResponse updateRideRequest(RideRequestRequest rideRequestRequest) {
        Optional<RideRequest> rideRequest = rideRequestRepository.findById(rideRequestRequest.getId());
        if (rideRequest.isPresent()) {
            RideRequest existingRideRequest = rideRequest.get();
            RideRequest updatedRideRequest = rideRequestHelper.toUpdate(rideRequestRequest, existingRideRequest);
            RideRequest savedRideRequest = rideRequestRepository.save(updatedRideRequest);
            return rideRequestHelper.toResponse(savedRideRequest);
        }
        return null;
    }

    public boolean cancelRideRequests(Long riderId) {
        Optional<List<RideRequest>> optionalRideRequests = rideRequestRepository.findAllByRiderId(riderId);
        if (optionalRideRequests.isPresent()) {
            List<RideRequest> rideRequest = optionalRideRequests.get();
            for (RideRequest existingRideRequest : rideRequest) {
                existingRideRequest.setRideRequestStatus(rideRequestStatusRepository.findByRideRequestStatus(ERideRequestStatus.CANCELLED_BY_RIDER).orElseThrow(null));
            }
            rideRequestRepository.saveAll(rideRequest);
            return true;
        }
        return false;
    }

    public boolean cancelRideRequest(Long rideRequestId) {
        Optional<RideRequest> optionalRideRequest = rideRequestRepository.findById(rideRequestId);
        if (optionalRideRequest.isPresent()) {
            RideRequest existingRideRequest = optionalRideRequest.get();
            existingRideRequest.setRideRequestStatus(rideRequestStatusRepository.findByRideRequestStatus(ERideRequestStatus.CANCELLED_BY_RIDER).orElseThrow(null));
            rideRequestRepository.save(existingRideRequest);
            return true;
        }
        return false;
    }
}

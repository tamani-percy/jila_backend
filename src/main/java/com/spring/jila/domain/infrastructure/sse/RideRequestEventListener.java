package com.spring.jila.domain.infrastructure.sse;

import com.spring.jila.domain.infrastructure.stream.RideRequestEventStream;
import com.spring.jila.dtos.responses.RideRequestResponse;
import com.spring.jila.models.ride.ERideRequestStatus;
import com.spring.jila.models.ride.RideRequest;
import com.spring.jila.repositories.RideRequestRepository;
import com.spring.jila.utilities.helpers.RideRequestHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.List;
import java.util.Optional;

@Component
public class RideRequestEventListener {

    private static final Logger logger = LoggerFactory.getLogger(RideRequestEventListener.class);
    private final RideRequestRepository rideRequestRepository;
    private final RideRequestEventStream rideRequestEventStream;
    private final RideRequestHelper rideRequestHelper;


    public RideRequestEventListener(RideRequestRepository rideRequestRepository, RideRequestEventStream rideRequestEventStream, RideRequestHelper rideRequestHelper) {
        this.rideRequestRepository = rideRequestRepository;
        this.rideRequestEventStream = rideRequestEventStream;
        this.rideRequestHelper = rideRequestHelper;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void handleRideRequestCreated(RideRequestResponse rideRequestResponse) {

        List<RideRequestResponse> rideRequests =
                rideRequestRepository.findAll().stream()
                        .filter(r -> r.getRideRequestStatus().getRideRequestStatus() == ERideRequestStatus.AVAILABLE)
                        .map(rideRequestHelper::toResponse)
                        .toList();

        rideRequestEventStream.publishRequests(rideRequests);
    }

}
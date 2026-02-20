package com.spring.jila.domain.events;

import lombok.Getter;

import java.time.LocalDateTime;

/**
 * Event published when a new ride request is created.
 * This event is transactional and fired AFTER the transaction commits.
 * Listeners use this to notify drivers of newly available ride requests.
 */
@Getter
public class RideRequestCreatedEvent {

    private final Long rideRequestId;
    private final Long riderId;
    private final String pickupLocation;
    private final String dropOffLocation;
    private final LocalDateTime requestedAt;

    public RideRequestCreatedEvent(
            Long rideRequestId,
            Long riderId,
            String pickupLocation,
            String dropOffLocation,
            LocalDateTime requestedAt) {

        this.rideRequestId = rideRequestId;
        this.riderId = riderId;
        this.pickupLocation = pickupLocation;
        this.dropOffLocation = dropOffLocation;
        this.requestedAt = requestedAt;
    }

}
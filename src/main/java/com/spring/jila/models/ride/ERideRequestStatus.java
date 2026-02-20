package com.spring.jila.models.ride;

public enum ERideRequestStatus {
    CREATED,
    AVAILABLE,
    SEARCHING,
    DRIVER_OFFERED,
    ACCEPTED,
    DRIVER_ARRIVED,
    RIDER_ONBOARD,
    COMPLETED,
    CANCELLED_BY_RIDER,
    CANCELLED_BY_DRIVER,
    NO_DRIVER_FOUND,
    EXPIRED
}

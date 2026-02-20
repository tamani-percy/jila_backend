package com.spring.jila.dtos.responses;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
public class RideRequestResponse {
    private Long id;
    private String pickupLocation;
    private String dropOffLocation;
    private RiderResponse rider;
    private TripResponse trip;
    private String rideRequestStatus;
    private LocalDateTime requestedAt;
}

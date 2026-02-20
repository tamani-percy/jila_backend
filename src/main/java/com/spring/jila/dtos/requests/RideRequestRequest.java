package com.spring.jila.dtos.requests;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class RideRequestRequest {
    private Long id;
    private String pickupLocation;
    private String dropOffLocation;
    private Long riderId;
    private String rideRequestStatus;
}

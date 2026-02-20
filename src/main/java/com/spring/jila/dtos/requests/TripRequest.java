package com.spring.jila.dtos.requests;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class TripRequest {
    private Long id;
    private Double distance;
    private Double fareTotal;
    private String tripStatus;
    private Long driverId;
    private Long vehicleId;
    private Long paymentId;
    private Long rideRequestId;
}

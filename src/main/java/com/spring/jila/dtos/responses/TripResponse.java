package com.spring.jila.dtos.responses;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
public class TripResponse {
    private Long id;
    private Long rideRequestId;
    private DriverResponse driver;
    private VehicleResponse vehicle;
    private String tripStatus;
    private Double fareTotal;
    private Double distance;
    private LocalDateTime endedAt;
    private LocalDateTime startedAt;
}

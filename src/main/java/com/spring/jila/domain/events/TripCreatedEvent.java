package com.spring.jila.domain.events;

import com.spring.jila.dtos.responses.DriverResponse;
import com.spring.jila.dtos.responses.VehicleResponse;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Data
@Setter
public class TripCreatedEvent {
    private Long id;
    private DriverResponse driverResponse;
    private VehicleResponse vehicleResponse;
    private String tripStatus;
    private Float fareTotal;
    private Float distance;
    private LocalDateTime endedAt;
    private LocalDateTime startedAt;
}
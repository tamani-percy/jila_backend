package com.spring.jila.dtos.requests;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class VehicleRequest {
    private Long id;
    private String make;
    private String model;
    private Integer year;
    private String color;
    private String plateNumber;
    private String chassisNumber;
    private String engineNumber;
    private Long driverId;
}

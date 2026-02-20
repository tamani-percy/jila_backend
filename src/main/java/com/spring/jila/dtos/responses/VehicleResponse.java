package com.spring.jila.dtos.responses;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class VehicleResponse {
    private Long id;
    private String make;
    private String model;
    private Integer year;
    private String color;
    private String plateNumber;
    private String chassisNumber;
    private String engineNumber;
    private DriverResponse driver;
}

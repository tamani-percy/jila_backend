package com.spring.jila.dtos.responses;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class DriverResponse {
    private Long id;
    private String name;
    private String nrc;
    private String email;
    private String phoneNumber;
    private String licenseNumber;
    private String driverStatus;
}

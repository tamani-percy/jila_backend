package com.spring.jila.dtos.requests;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class DriverRequest {
    private Long id;
    private String name;
    private String nrc;
    private String email;
    private String phoneNumber;
    private String password;
    private String licenseNumber;
    private String driverStatus;
}

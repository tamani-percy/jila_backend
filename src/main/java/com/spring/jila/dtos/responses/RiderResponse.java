package com.spring.jila.dtos.responses;


import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class RiderResponse {
    private Long id;
    private String name;
    private String nrc;
    private String email;
    private String phoneNumber;
}
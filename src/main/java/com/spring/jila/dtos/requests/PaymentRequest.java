package com.spring.jila.dtos.requests;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class PaymentRequest {
    private Float amount;
    private String currency;
    private String paymentMethod;
    private Long tripId;
}

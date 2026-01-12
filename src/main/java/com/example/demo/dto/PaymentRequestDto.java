package com.example.demo.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class PaymentRequestDto {

    private Long orderId;
    private String paymentMethod;
    private BigDecimal amount;
}

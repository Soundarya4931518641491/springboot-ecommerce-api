package com.example.demo.dto;

import java.math.BigDecimal;
import java.util.Date;

import lombok.Data;

@Data
public class PaymentDto {

    private Long id;
    private Long orderId;
    private String paymentMethod;
    private BigDecimal amount;
    private Date paymentDate;
    private String status;
    
    private OrderDto orderDto;
}

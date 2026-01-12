package com.example.demo.dto;

import java.util.Date;

import lombok.Data;

@Data
public class ShipmentRequestDto {

    private Long orderId;
    private String carrier;
    private String staus;
    private Date deliveryDate;
}

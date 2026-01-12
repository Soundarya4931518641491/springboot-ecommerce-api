package com.example.demo.dto;

import java.util.Date;

import lombok.Data;

@Data
public class ShipmentDto {

    private Long id;
    private Long orderId;
    private Date shipmentDate;
    private Date deliveryDate;
    private String carrier;
    private String trackingNumber;
    private String status;
}

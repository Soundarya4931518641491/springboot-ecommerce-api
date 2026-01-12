package com.example.demo.service;

import com.example.demo.dto.ShipmentRequestDto;
import com.example.demo.dto.WrapperDto;

public interface ShipmentService {

    WrapperDto createShipment(ShipmentRequestDto requestDto);

    WrapperDto trackShipment(Long orderId);
}

package com.example.demo.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.dto.ShipmentRequestDto;
import com.example.demo.dto.WrapperDto;
import com.example.demo.service.ShipmentService;


@RestController
@RequestMapping("/shipments")
public class ShipmentController {

    ShipmentService shipmentService;
    
    
    public ShipmentController(ShipmentService shipmentService) {
        this.shipmentService = shipmentService;
    }

    @PostMapping("/create")
    public WrapperDto createShipment(@RequestBody ShipmentRequestDto requestDto) {
        return shipmentService.createShipment(requestDto);
    }

    @GetMapping("/{orderId}")
    public WrapperDto trackShipment(@PathVariable("orderId") Long orderId) {
        return shipmentService.trackShipment(orderId);
    }
}

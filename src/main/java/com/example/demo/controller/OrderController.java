package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.OrderDto;
import com.example.demo.dto.WrapperDto;
import com.example.demo.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/create")
    public OrderDto placeOrder(@RequestBody OrderDto orderDto) {
        return orderService.placeOrder(orderDto);
    }

	   @GetMapping("/{id}")
	    public OrderDto getOrder(@PathVariable("id") Long id) {
	        return orderService.getOrder(id);
	    }
	    
	    

    @PutMapping("/{id}/status")
    public ResponseEntity<OrderDto> updateOrderStatus(
            @PathVariable ("id") Long id,
            @RequestParam ("status")String status) {

        OrderDto response = orderService.updateOrderStatus(id, status);
        return ResponseEntity.ok(response);
    }


    @PutMapping("/{id}/cancel")
    public ResponseEntity<OrderDto> cancelOrder(@PathVariable("id") Long id) {
       OrderDto response= orderService.cancelOrder(id);
       return ResponseEntity.ok(response);
    }
    
	@GetMapping(value = "/getall")
	public WrapperDto getAllProducts() {
		WrapperDto wrapperDto = orderService.getAllList();
		return wrapperDto;
	}
    
    
}

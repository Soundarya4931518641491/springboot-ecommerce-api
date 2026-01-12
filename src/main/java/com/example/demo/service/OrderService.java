package com.example.demo.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dto.OrderDto;
import com.example.demo.dto.WrapperDto;

@Service
public interface OrderService {

	public OrderDto placeOrder(OrderDto orderDto);

	public OrderDto getOrder(Long id);

	public OrderDto updateOrderStatus(Long id, String status);

	public OrderDto cancelOrder(Long id);
	
	public WrapperDto getAllList();

	public WrapperDto getAllOrders();



}

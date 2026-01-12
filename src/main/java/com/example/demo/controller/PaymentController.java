package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.PaymentRequestDto;
import com.example.demo.dto.WrapperDto;
import com.example.demo.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {
	
	
	    @Autowired
	    private PaymentService paymentService;

	    @PostMapping("/create")
	    public WrapperDto processPayment(@RequestBody PaymentRequestDto requestDto) {
	        return paymentService.processPayment(requestDto);
	    }

	    @GetMapping("/{id}")
	    public WrapperDto getPaymentById(@PathVariable("id") Long id) {
	        return paymentService.getPaymentById(id);
	    }
	}




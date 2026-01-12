package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.dto.PaymentRequestDto;
import com.example.demo.dto.WrapperDto;

@Service
public interface PaymentService   {

    WrapperDto processPayment(PaymentRequestDto requestDto);

    WrapperDto getPaymentById(Long id);
}

package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.dto.CustomerDto;
import com.example.demo.dto.WrapperDto;

@Service
public interface CustomerService  {
	
	public WrapperDto createCustomer(CustomerDto customerDto);
	

}

package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.BaseDto;
import com.example.demo.dto.LoginResponseDto;
import com.example.demo.dto.UserDto;
import com.example.demo.dto.WrapperDto;
import com.example.demo.service.UserService;

import lombok.extern.log4j.Log4j2;

@Log4j2
@RestController
@RequestMapping(value = "/user")
@CrossOrigin("*")
public class UserController {
	
	@Autowired
	UserService userService;
	
	@PostMapping(value = "/signup")
	public UserDto register(@RequestBody UserDto userDto) {
		log.info("UserController Started ---> Register");
		UserDto userDtos = userService.registerUser(userDto);
		log.info("UserController Ended ---> Register");
		return userDtos;
	}
	
	@PostMapping(value = "/signin")
	public LoginResponseDto login(@RequestBody UserDto userDto) {
		log.info("UserController Started ---> Login");
		LoginResponseDto loginResponse = userService.loginUser(userDto);
		log.info("UserController Ended ---> Login");
		return loginResponse;
	}
	
	@GetMapping(value= "/getall")
	public WrapperDto getAllUsers() {
		log.info("UserController Started ---> GetAllUsers");
		WrapperDto wrapperDto = userService.getAllUsers();
		log.info("UserController Ended ---> GetAllUsers");
		return wrapperDto;
 	}
	
	@PostMapping(value = "/update")
	public UserDto updateUser(@RequestBody UserDto userDto) {
		log.info("UserController Started ---> UpdateUser");
		UserDto userDtos = userService.updateUser(userDto);
		log.info("UserController Ended ---> UpdateUser");
		return userDtos;
	}
	
	@PostMapping(value = "/delete")
	public BaseDto deleteById(@RequestBody UserDto userDto) {
		log.info("UserController Started ---> DeleteById");
		BaseDto deleteResponse = userService.deleteById(userDto);
		log.info("UserController Ended ---> DeleteById");
		return deleteResponse;
	}
	
	@PostMapping(value = "/getbyid")
	public UserDto getUserById(@RequestBody UserDto userDto) {
		UserDto userDtos = userService.getUserById(userDto);
		return userDtos;
	}

}

package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.dto.BaseDto;
import com.example.demo.dto.LoginResponseDto;
import com.example.demo.dto.UserDto;
import com.example.demo.dto.WrapperDto;

@Service
public interface UserService {

	public UserDto registerUser(UserDto userDto);
	
	public LoginResponseDto loginUser(UserDto userDto);

	public WrapperDto getAllUsers();

	public UserDto updateUser(UserDto userDto);

	public BaseDto deleteById(UserDto userDto);

	public UserDto getUserById(UserDto userDto);

}

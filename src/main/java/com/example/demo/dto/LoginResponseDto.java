package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;

public class LoginResponseDto extends BaseDto {

	@Getter
	@Setter
	public String message;

	@Getter
	@Setter
	public String token;
	
	@Getter
	@Setter
	public String userName;
	
	@Getter
	@Setter
	public int userId;

}

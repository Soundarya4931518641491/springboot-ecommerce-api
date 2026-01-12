package com.example.demo.dto;

import java.util.Date;

import lombok.Getter;
import lombok.Setter;

public class UserDto extends BaseDto {

	@Getter
	@Setter
	private int id;

	@Getter
	@Setter
	private String name;

	@Getter
	@Setter
	private String mobile;

	@Getter
	@Setter
	private String email;

	@Getter
	@Setter
	private String password;

	@Getter
	@Setter
	private String gender;

	@Getter
	@Setter
	private int age;

	@Getter
	@Setter
	private Date createdDate;
	
	@Getter
	@Setter
	private String createdBy;
	

	@Getter
	@Setter
	private String Role = "USER";

}

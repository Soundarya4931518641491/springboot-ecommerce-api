package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;

public class BaseDto {

	@Getter
	@Setter
	private int statusCode;

	@Getter
	@Setter
	private String errorDescription;

}

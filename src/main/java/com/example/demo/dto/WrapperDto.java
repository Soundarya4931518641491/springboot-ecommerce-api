package com.example.demo.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

public class WrapperDto extends BaseDto {

	@Getter
	@Setter
	int count;

	@Getter
	@Setter
	List<UserDto> userDtoList;

	@Getter
	@Setter
	List<CategoryDto> categoryDtoList;
	
	@Getter
	@Setter
	List<ProductDto> productDtoList;
	
	@Getter
	@Setter
	private List<OrderDto> orderDtoList;

	@Getter
	@Setter
	private List<PaymentDto> paymentDtoList;

	


	@Getter
	@Setter
    private long totalRecords;
	@Getter
	@Setter
    private int pageNumber;
	@Getter
	@Setter
    private int pageSize;
	@Getter
	@Setter
    private int totalPages;
	@Getter
	@Setter
    private int statusCode;
	

}

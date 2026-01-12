package com.example.demo.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import com.example.demo.enums.ProductEnum;

import lombok.Data;

@Data
public class ProductDto extends BaseDto {

/*	private int id;

	private String name;

	private CategoryDto categoryDto;

	private String price;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;
*/
	  private Long id;
	    private String name;
	    private BigDecimal price;
	    private Integer stock;
	    private String status;

	    private String createdBy;
	    private Date createdDate;
	    private String modifiedBy;
	    private Date modifiedDate;
	    
	    private Date createdTime;

	    private CategoryDto categoryDto;
	
	
}


package com.example.demo.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class OrderItemDto {
	
	private Long id;
	
	private Long orderId;

    private Long productId;

    private String productName;

    private Integer quantity;

    private BigDecimal price;

	public void setId(Long id) {
		// TODO Auto-generated method stub
		
	}
}

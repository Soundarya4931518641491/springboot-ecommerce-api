
package com.example.demo.dto;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import lombok.Data;

@Data
public class OrderDto  extends BaseDto{

    private Long id;
    
    private Long customerId;

    private String customerName;

    private Date orderDate;

    private String status;
    
    private BigDecimal totalAmount;
    
    private String createdBy;

    private Date createdDate;

    private String modifiedBy;

    private Date modifiedDate;
    
    private List<OrderItemDto> orderItems;
}

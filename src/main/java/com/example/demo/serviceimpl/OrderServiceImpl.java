package com.example.demo.serviceimpl;


import java.math.BigDecimal;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.CustomerDto;
import com.example.demo.dto.OrderDto;
import com.example.demo.dto.OrderItemDto;
import com.example.demo.dto.WrapperDto;
import com.example.demo.entity.CustomerEntity;
import com.example.demo.entity.OrderEntity;
import com.example.demo.entity.OrderItemEntity;
import com.example.demo.entity.ProductEntity;
import com.example.demo.enums.ErrorCodeDescription;
import com.example.demo.exception.RestException;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.OrderItemRepository;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.OrderService;

import lombok.extern.log4j.Log4j2;

@Log4j2
@Service
public class OrderServiceImpl implements OrderService{

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private CustomerRepository customerRepository;
/*
    @Transactional
    public OrderDto placeOrder(OrderDto orderDto) {

        CustomerEntity customer = customerRepository.findById(orderDto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        OrderEntity order = new OrderEntity();
        order.setCustomerId(customer.getId());
        order.setCustomerName(customer.getName());
        order.setOrderDate(new Date());
        order.setCreatedDate(new Date());
        order.setStatus("PLACED");

        order = orderRepository.save(order);

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (OrderItemDto itemDto : orderDto.getOrderItems()) {

            ProductEntity product = productRepository.findById(itemDto.getProductId())
                    .orElseThrow(() ->
                            new RuntimeException("Product not found: " + itemDto.getProductId())
                    );

            if (product.getStock() < itemDto.getQuantity()) {
                throw new RuntimeException(
                        "Insufficient stock for product: " + product.getName()
                );
            }

            // reduce stock
            product.setStock(product.getStock() - itemDto.getQuantity());
            productRepository.save(product);

            BigDecimal itemTotal =
                    product.getPrice()
                           .multiply(BigDecimal.valueOf(itemDto.getQuantity()));

            totalAmount = totalAmount.add(itemTotal);

            OrderItemEntity orderItem = new OrderItemEntity();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(itemDto.getQuantity());
            orderItem.setPrice(product.getPrice());

            orderItemRepository.save(orderItem);
        }

        order.setTotalAmount(totalAmount);
        orderRepository.save(order);

        orderDto.setId(order.getId());
        orderDto.setTotalAmount(totalAmount);

        return orderDto;
    }
*/
    
    
    @Override
    @Transactional
    public OrderDto placeOrder(OrderDto orderDto) {

        OrderDto response = new OrderDto();

        try {
            // 1. Validate request
            validateOrder(orderDto);

            // 2. Validate customer
            CustomerEntity customer = customerRepository.findById(orderDto.getCustomerId())
                    .orElseThrow(() -> new RestException(
                            ErrorCodeDescription.ERROR_NOT_FOUND,
                            "Customer not found"
                    ));

            for (OrderItemDto itemDto : orderDto.getOrderItems()) {

                ProductEntity product = productRepository.findById(itemDto.getProductId())
                        .orElseThrow(() -> new RestException(
                                ErrorCodeDescription.ERROR_NOT_FOUND,
                                "Product not found with id: " + itemDto.getProductId()
                        ));

                if (itemDto.getQuantity() == null || itemDto.getQuantity() <= 0) {
                    throw new RestException(
                            ErrorCodeDescription.ERROR_VALIDATION,
                            "Quantity must be greater than zero"
                    );
                }

                if (product.getStock() < itemDto.getQuantity()) {
                    throw new RestException(
                            ErrorCodeDescription.ERROR_OUT_OF_STOCK,
                            "Out of stock for product: " + product.getName()
                    );
                }
            }
            
            
            // 3. Create Order
            OrderEntity order = new OrderEntity();
            order.setCustomerId(customer.getId());
            order.setCustomerName(customer.getName());
            order.setOrderDate(new Date());
            order.setCreatedDate(new Date());
            order.setStatus("PLACED");
            order.setModifiedBy("System Admin");
            order.setModifiedDate(new Date());
            order.setCreatedBy("Admin");
            

            order = orderRepository.save(order);

            BigDecimal totalAmount = BigDecimal.ZERO;

            // 4. Process order items
            for (OrderItemDto itemDto : orderDto.getOrderItems()) {

                
                ProductEntity product = productRepository.findById(itemDto.getProductId())
                        .orElseThrow(() -> new RestException(
                                ErrorCodeDescription.ERROR_NOT_FOUND,
                                "Product not found with id: " + itemDto.getProductId()
                        ));

                // Validate stock
                if (itemDto.getQuantity() <= 0) {
                    throw new RestException(
                            ErrorCodeDescription.ERROR_VALIDATION,
                            "Quantity must be greater than zero"
                    );
                }

                if (product.getStock() < itemDto.getQuantity()) {
                    throw new RestException(
                            ErrorCodeDescription.ERROR_VALIDATION,
                            "Insufficient stock for product: " + product.getName()
                    );
                }

                // Reduce stock
                product.setStock(product.getStock() - itemDto.getQuantity());
                productRepository.save(product);

                // Calculate amount
                BigDecimal itemTotal = product.getPrice()
                        .multiply(BigDecimal.valueOf(itemDto.getQuantity()));

                totalAmount = totalAmount.add(itemTotal);

                // Save order item
                OrderItemEntity orderItem = new OrderItemEntity();
                orderItem.setOrder(order);
                orderItem.setProduct(product);
                orderItem.setQuantity(itemDto.getQuantity());
                orderItem.setPrice(product.getPrice());

                orderItemRepository.save(orderItem);
            }

            // 5. Update order total
            order.setTotalAmount(totalAmount);
            orderRepository.save(order);

            // 6. Response
            response.setId(order.getId());
            response.setTotalAmount(totalAmount);
            response.setErrorDescription("Order placed successfully");
            response.setStatusCode(0);
            

        }
        catch (RestException ex) {
            response.setStatusCode(ex.getErrorCodeDescription().getErrorCode());
            response.setErrorDescription(ex.getMessage());
        }
        catch (DataAccessException dae) {
            response.setStatusCode(ErrorCodeDescription.ERROR_DATABASE.getErrorCode());
            response.setErrorDescription("Database error while placing order");
            log.error("Database error in placeOrder()", dae);
        }
        catch (Exception ex) {
            response.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
            response.setErrorDescription(
                    ErrorCodeDescription.ERROR_GENERIC.getErrorDescription()
            );
            log.error("Unexpected error in placeOrder()", ex);
        }

        return response;
    }

    
    private void validateOrder(OrderDto orderDto) {

        if (orderDto == null) {
            throw new RestException(
                    ErrorCodeDescription.ERROR_ORDER_DATA_IS_NULL,
                    "Order data must not be null"
            );
        }

        if (orderDto.getCustomerId() == null || orderDto.getCustomerId() <= 0) {
            throw new RestException(
                    ErrorCodeDescription.ERROR_CUSTOMER_ID_IS_INVALID,
                    "Invalid customer id"
            );
        }

        if (orderDto.getOrderItems() == null || orderDto.getOrderItems().isEmpty()) {
            throw new RestException(
                    ErrorCodeDescription.ERROR_ORDER_ITEMS_IS_EMPTY,
                    "Order items must not be empty"
            );
        }
    }

 /*   public OrderDto getOrder(Long id) {
        OrderEntity order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        OrderDto dto = new OrderDto();
        dto.setId(order.getId());
        dto.setCustomerName(order.getCustomerName());
        dto.setOrderDate(order.getOrderDate());
        dto.setStatus(order.getStatus());

        return dto;
    }
  */  
    
    public OrderDto getOrder(Long id)  throws RestException{
        if (id == null || id <= 0) {
            throw new RestException(ErrorCodeDescription.ERROR_INVALID_ID, "Invalid order ID: " + id);
        }

        OrderEntity order = orderRepository.findById(id)
                .orElseThrow(() -> new RestException(ErrorCodeDescription.ERROR_NOT_FOUND, "Order not found with ID: " + id));

        OrderDto dto = new OrderDto();
        dto.setId(order.getId());
        dto.setCustomerName(order.getCustomerName());
        dto.setOrderDate(order.getOrderDate());
        dto.setStatus(order.getStatus());

        return dto;
    }


    @Transactional
    public OrderDto updateOrderStatus(Long id, String status) {

        OrderDto response = new OrderDto();

        try {
            // 1. Validate input
            if (id == null) {
                throw new RestException(
                        ErrorCodeDescription.ERROR_CUSTOMER_DATA_IS_NULL,
                        "Order ID is required"
                );
            }

            if (status == null || status.isBlank()) {
                throw new RestException(
                        ErrorCodeDescription.ERROR_ORDER_STATUS_IS_NULL,
                        "Status cannot be empty"
                );
            }

            // 2. Validate allowed status values
            List<String> allowedStatuses = List.of("PLACED", "SHIPPED", "DELIVERED", "CANCELLED");
            String newStatus = status.toUpperCase();

            log.info("newStatus-------------->" + newStatus);

            if (!allowedStatuses.contains(newStatus)) {
                throw new RestException(
                        ErrorCodeDescription.ERROR_ORDER_STATUS_IS_INVALID,
                        "Invalid status value: " + newStatus
                );
            }

            // 3. Fetch order
            OrderEntity order = orderRepository.findById(id)
                    .orElseThrow(() -> new RestException(
                            ErrorCodeDescription.ERROR_ORDER_ID_IS_NOT_FOUND,
                            "Order ID not found"
                    ));

            // ✅ READ current status BEFORE updating
            String currentStatus = order.getStatus();
            log.info("currentStatus-------------->" + currentStatus);

            // 4. Validate status transition
            Map<String, List<String>> allowedTransitions = Map.of(
                    "PLACED", List.of("SHIPPED", "CANCELLED"),
                    "SHIPPED", List.of("DELIVERED", "CANCELLED"),
                    "DELIVERED", List.of(),
                    "CANCELLED", List.of()
            );

            if (!allowedTransitions.get(currentStatus).contains(newStatus)) {
                throw new RestException(
                        ErrorCodeDescription.ERROR_ORDER_STATUS_TRANSITION_INVALID,
                        "Cannot change order status from " + currentStatus + " to " + newStatus
                );
            }

            // 5. Update order status ONLY AFTER validation
            order.setStatus(newStatus);
            order.setModifiedDate(new Date());
            orderRepository.save(order);

            // 6. Response
            response.setId(order.getId());
            response.setStatus(order.getStatus());
            response.setErrorDescription("Order status updated successfully");
            response.setStatusCode(0);

        } catch (RestException ex) {
            response.setStatusCode(ex.getErrorCodeDescription().getErrorCode());
            response.setErrorDescription(ex.getMessage());
        } catch (DataAccessException dae) {
            response.setStatusCode(ErrorCodeDescription.ERROR_DATABASE.getErrorCode());
            response.setErrorDescription("Database error while updating order status");
        } catch (Exception ex) {
            response.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
            response.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
        }

        return response;
    }

    
    @Transactional
    public OrderDto cancelOrder(Long id) {

        OrderDto response = new OrderDto();

        try {
            // 1. Validate id
            if (id == null || id <= 0) {
                throw new RestException(
                        ErrorCodeDescription.ERROR_ORDER_ID_IS_NOT_FOUND,
                        "Invalid order id"
                );
            }

            // 2. Fetch order
            OrderEntity order = orderRepository.findById(id)
                    .orElseThrow(() -> new RestException(
                            ErrorCodeDescription.ERROR_ORDER_ID_IS_NOT_FOUND,
                            "Order not found with id: " + id
                    ));

            // 3. Allow cancel ONLY for PLACED or SHIPPED
            if (!"PLACED".equals(order.getStatus()) &&
                !"SHIPPED".equals(order.getStatus())) {

                throw new RestException(
                        ErrorCodeDescription.ERROR_ORDER_CANNOT_BE_CANCELLED,
                        "Order cannot be cancelled in status: " + order.getStatus()
                );
            }

            // 4. Restore stock
            for (OrderItemEntity item : order.getOrderItems()) {
                ProductEntity product = item.getProduct();
                product.setStock(product.getStock() + item.getQuantity());
                productRepository.save(product);
            }

            // 5. Update order status
            order.setStatus("CANCELLED");
            order.setModifiedDate(new Date());
            orderRepository.save(order);

            // 6. Success response
            response.setId(order.getId());
            response.setStatus(order.getStatus());
            response.setStatusCode(0);
            response.setErrorDescription("Order cancelled successfully");

        } catch (RestException ex) {
            response.setStatusCode(ex.getErrorCodeDescription().getErrorCode());
            response.setErrorDescription(ex.getMessage());

        } catch (DataAccessException dae) {
            response.setStatusCode(ErrorCodeDescription.ERROR_DATABASE.getErrorCode());
            response.setErrorDescription("Database error while cancelling order");

        } catch (Exception ex) {
            response.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
            response.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
        }

        return response;
    }
  
    


/*
    @Override
    public WrapperDto getAllList() {
        WrapperDto wrapperDto = new WrapperDto();
        try {
            // Fetch all data from repository
            List<OrderEntity> entityList = orderRepository.findAll(); // replace MyEntity and myRepository with actual ones

            // Check if list is empty
            if (entityList == null || entityList.isEmpty()) {
                wrapperDto.setStatusCode(ErrorCodeDescription.ERROR_NO_DATA.getErrorCode());
                wrapperDto.setErrorDescription(ErrorCodeDescription.ERROR_NO_DATA.getErrorDescription());
            } else {
                // Wrap the data
                wrapperDto.setStatusCode(ErrorCodeDescription.SUCCESS.getErrorCode());
                wrapperDto.setErrorDescription(ErrorCodeDescription.SUCCESS.getErrorDescription());
               // wrapperDto.setData(entityList); // assuming WrapperDto has setData()
            }

        } catch (Exception exception) {
            exception.printStackTrace();
            wrapperDto.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
            wrapperDto.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
        }
        return wrapperDto;
    }
    */
    @Override
    public WrapperDto getAllList() {
        WrapperDto wrapperDto = new WrapperDto();

        try {
            List<OrderEntity> orderEntities = orderRepository.findAll();

            if (orderEntities == null || orderEntities.isEmpty()) {
                wrapperDto.setStatusCode(200);
                wrapperDto.setErrorDescription("No order data found");
                wrapperDto.setCount(0);
                wrapperDto.setOrderDtoList(Collections.emptyList());
                return wrapperDto;
            }

            List<OrderDto> orderDtoList = orderEntities.stream().map(order -> {
                OrderDto dto = new OrderDto();
                dto.setId(order.getId());
                dto.setCustomerName(order.getCustomerName());
                dto.setOrderDate(order.getOrderDate());
                dto.setStatus(order.getStatus());

                // Map Order Items (optional but recommended)
                if (order.getOrderItems() != null) {
                    List<OrderItemDto> itemDtos = order.getOrderItems().stream()
                            .map(item -> {
                                OrderItemDto itemDto = new OrderItemDto();
                                itemDto.setId(item.getId());
                                itemDto.setQuantity(item.getQuantity());
                                itemDto.setPrice(item.getPrice());
                                itemDto.setProductId(item.getProduct().getId());
                                return itemDto;
                            })
                            .collect(Collectors.toList());

                    dto.setOrderItems(itemDtos);
                }

                return dto;
            }).collect(Collectors.toList());

            wrapperDto.setOrderDtoList(orderDtoList);
            wrapperDto.setCount(orderDtoList.size());
            wrapperDto.setStatusCode(200);
            wrapperDto.setErrorDescription("Order data fetched successfully");

        } catch (Exception e) {
            e.printStackTrace();
            wrapperDto.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
            wrapperDto.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
        }

        return wrapperDto;
    }

	@Override
	public WrapperDto getAllOrders() {
		// TODO Auto-generated method stub
		return null;
	}


}

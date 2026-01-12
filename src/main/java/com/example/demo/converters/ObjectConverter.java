package com.example.demo.converters;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import com.example.demo.dto.CategoryDto;
import com.example.demo.dto.OrderDto;
import com.example.demo.dto.PaymentDto;
import com.example.demo.dto.ProductDto;
import com.example.demo.dto.UserDto;
import com.example.demo.entity.CategoryEntity;
import com.example.demo.entity.OrderEntity;
import com.example.demo.entity.PaymentEntity;
import com.example.demo.entity.ProductEntity;
import com.example.demo.entity.UserEntity;
import com.example.demo.enums.ProductEnum;

public class ObjectConverter {

	public static UserEntity userDtoToUser(UserDto userDto) {
		UserEntity user = new UserEntity();
		user.setId(userDto.getId());
		user.setName(userDto.getName());
		user.setMobile(userDto.getMobile());
		user.setEmail(userDto.getEmail());
		user.setGender(userDto.getGender());
		user.setAge(userDto.getAge());
		user.setCreatedDate(userDto.getCreatedDate());
		user.setCreatedBy(userDto.getCreatedBy());
		user.setRole(userDto.getRole());
		return user;
	}

	public static UserDto userToUserDto(UserEntity user) {
		UserDto userDto = new UserDto();
		userDto.setId(user.getId());
		userDto.setName(user.getName());
		userDto.setMobile(user.getMobile());
		userDto.setEmail(user.getEmail());
		userDto.setGender(user.getGender());
		userDto.setAge(user.getAge());
		userDto.setCreatedDate(user.getCreatedDate());
		userDto.setCreatedBy(user.getCreatedBy());
		userDto.setRole(user.getRole());

		return userDto;
	}

	public static List<UserEntity> userDtoListToUserList(List<UserDto> userDtoList) {
		List<UserEntity> userList = userDtoList.stream().map(ObjectConverter::userDtoToUser)
				.collect(Collectors.toList());
		return userList;
	}

	public static List<UserDto> userListToUserDtoList(List<UserEntity> userList) {
		List<UserDto> userDtoList = userList.stream().map(ObjectConverter::userToUserDto).collect(Collectors.toList());
		return userDtoList;
	}
	
	
    // Convert DTO to Entity
    public static OrderEntity orderDtoToOrder(OrderDto dto) {
        if (dto == null) return null;

        OrderEntity order = new OrderEntity();
        order.setId(dto.getId());
        order.setCustomerId(dto.getCustomerId());
        order.setCustomerName(dto.getCustomerName());
        order.setOrderDate(dto.getOrderDate());
        order.setCreatedBy(dto.getCreatedBy());
        order.setCreatedDate(dto.getCreatedDate());
        order.setModifiedBy(dto.getModifiedBy());
        order.setModifiedDate(dto.getModifiedDate());
        order.setStatus(dto.getStatus());
        order.setTotalAmount(dto.getTotalAmount());

        // For now, skip mapping orderItems, payments, shipments
        return order;
    }
    
    // Convert Entity to DTO
    public static OrderDto orderToOrderDto(OrderEntity order) {
        if (order == null) return null;

        OrderDto dto = new OrderDto();
        dto.setId(order.getId());
        dto.setCustomerId(order.getCustomerId());
        dto.setCustomerName(order.getCustomerName());
        dto.setOrderDate(order.getOrderDate());
        dto.setCreatedBy(order.getCreatedBy());
        dto.setCreatedDate(order.getCreatedDate());
        dto.setModifiedBy(order.getModifiedBy());
        dto.setModifiedDate(order.getModifiedDate());
        dto.setStatus(order.getStatus());
        dto.setTotalAmount(order.getTotalAmount());

        // For now, skip mapping orderItems, payments, shipments
        return dto;
    }
	

	public static CategoryEntity categoryDtoToCategory(CategoryDto categoryDto) {
	    if (categoryDto == null) {
	        return null; // <-- handle null safely here
	    }

	    CategoryEntity category = new CategoryEntity();
	    category.setId(categoryDto.getId());
	    category.setName(categoryDto.getName());
	    return category;
	}

	public static CategoryDto categoryToCategoryDto(CategoryEntity category) {
	    if (category == null) {
	        return null; // safely return null
	    }
	    CategoryDto categoryDto = new CategoryDto();
	    categoryDto.setId(category.getId());
	    categoryDto.setName(category.getName());
	    return categoryDto;
	}
	
	  public static PaymentEntity paymentDtoToPayment(PaymentDto paymentDto) {
	        if (paymentDto == null) return null;

	        PaymentEntity payment = new PaymentEntity();
	        payment.setId(paymentDto.getId());
	        payment.setPaymentMethod(paymentDto.getPaymentMethod());
	        payment.setAmount(paymentDto.getAmount());
	        payment.setPaymentDate(paymentDto.getPaymentDate());
	        payment.setStatus(paymentDto.getStatus());

	        // Map order if available
	        if (paymentDto.getOrderId() != null) {
	            payment.setOrder(ObjectConverter.orderDtoToOrder(paymentDto.getOrderDto()));
	        }

	        return payment;
	    }

	  

	    // Entity -> DTO
	    public static PaymentDto paymentToPaymentDto(PaymentEntity payment) {
	        if (payment == null) return null;

	        PaymentDto paymentDto = new PaymentDto();
	        paymentDto.setId(payment.getId());
	        paymentDto.setPaymentMethod(payment.getPaymentMethod());
	        paymentDto.setAmount(payment.getAmount());
	        paymentDto.setPaymentDate(payment.getPaymentDate());
	        paymentDto.setStatus(payment.getStatus());

	        // Map order if available
	        if (payment.getOrder() != null) {
	            paymentDto.setOrderDto(ObjectConverter.orderToOrderDto(payment.getOrder()));
	        }

	        return paymentDto;
	    }


	public static List<CategoryEntity> categoryDtoListToCategoryList(List<CategoryDto> categoryDtoList) {
		List<CategoryEntity> categoryList = categoryDtoList.stream().map(ObjectConverter::categoryDtoToCategory)
				.collect(Collectors.toList());
		return categoryList;
	}

	public static List<CategoryDto> categoryListToCategoryDtoList(List<CategoryEntity> categoryList) {
		List<CategoryDto> categoryDtoList = categoryList.stream().map(ObjectConverter::categoryToCategoryDto)
				.collect(Collectors.toList());
		return categoryDtoList;
	}

	/*public static ProductEntity productDtoToProduct(ProductDto productDto) {
		ProductEntity product = new ProductEntity();
		product.setId(productDto.getId());
		product.setName(productDto.getName());
		product.setPrice(productDto.getPrice());
		product.setCreatedBy(productDto.getCreatedBy());
		product.setCreatedDate(product.getCreatedDate());
		product.setModifiedBy(productDto.getModifiedBy());
	    product.setModifiedDate(productDto.getModifiedDate());
		product.setCategory(ObjectConverter.categoryDtoToCategory(productDto.getCategoryDto()));
		return product;
	}

	public static ProductDto productToProductDto(ProductEntity product) {
		ProductDto productDto = new ProductDto();
		productDto.setId(product.getId());
		productDto.setName(product.getName());
		productDto.setPrice(product.getPrice());
		productDto.setCreatedBy(product.getCreatedBy());
		productDto.setCreatedDate(product.getCreatedDate());
		productDto.setModifiedBy(product.getModifiedBy());
		productDto.setModifiedDate(product.getModifiedDate());
		productDto.setCategoryDto(ObjectConverter.categoryToCategoryDto(product.getCategory()));
		return productDto;
	}
	*/
	
	
	

	/*public static ProductDto productToProductDto(ProductEntity product) {

	    ProductDto productDto = new ProductDto();

	    productDto.setId(product.getId());
	    productDto.setName(product.getName());
	    productDto.setPrice(product.getPrice());
	    productDto.setStock(product.getStock());
	    productDto.setStatus(product.getStatus().name());

	    productDto.setCreatedBy(product.getCreatedBy());
	    productDto.setCreatedTime(product.getCreatedTime());
	    productDto.setModifiedBy(product.getModifiedBy());
	    productDto.setModifiedDate(product.getModifiedDate());

	    if (product.getCategory() != null) {
	        productDto.setCategoryDto(
	            ObjectConverter.categoryToCategoryDto(product.getCategory())
	        );
	    }

	    return productDto;
	}
*/
	
	 

    public static ProductEntity productDtoToProduct(ProductDto productDto) {
        if (productDto == null) return null;

        ProductEntity product = new ProductEntity();
        Date now = new Date();

        product.setId(productDto.getId());
        product.setName(productDto.getName());
        product.setPrice(productDto.getPrice());
        product.setCreatedBy(productDto.getCreatedBy());
        product.setCreatedDate(productDto.getCreatedDate() != null ? productDto.getCreatedDate() : now);
        product.setModifiedBy(productDto.getModifiedBy() != null ? productDto.getModifiedBy() : productDto.getCreatedBy());
        product.setModifiedDate(productDto.getModifiedDate() != null ? productDto.getModifiedDate() : now);

        // Status enum handling
        if (productDto.getStatus() != null) {
            try {
                product.setStatus(ProductEnum.valueOf(productDto.getStatus()));
            } catch (IllegalArgumentException e) {
                product.setStatus(ProductEnum.ACTIVE); // fallback
            }
        } else {
            product.setStatus(ProductEnum.ACTIVE);
        }

        // Null-safe category
        product.setCategory(categoryDtoToCategory(productDto.getCategoryDto()));

        // Null-safe stock
        product.setStock(productDto.getStock() != null ? productDto.getStock() : 0);

        return product;
    }

    public static ProductDto productToProductDto(ProductEntity product) {
        if (product == null) return null;

        ProductDto productDto = new ProductDto();
        productDto.setId(product.getId());
        productDto.setName(product.getName());
        productDto.setPrice(product.getPrice());
        productDto.setCreatedBy(product.getCreatedBy());
        productDto.setCreatedDate(product.getCreatedDate());
        productDto.setModifiedBy(product.getModifiedBy());
        productDto.setModifiedDate(product.getModifiedDate());
        productDto.setCreatedTime(new Date());
        productDto.setCategoryDto(categoryToCategoryDto(product.getCategory()));
        productDto.setStatus(product.getStatus() != null ? product.getStatus().name() : null);
        productDto.setStock(product.getStock());

        return productDto;
    }
	

	public static List<ProductDto> productListToProductDtoList(List<ProductEntity> product) {
		List<ProductDto> productDtoList = product.stream().map(ObjectConverter::productToProductDto)
				.collect(Collectors.toList());
		return productDtoList;
	}

	public static List<ProductEntity> productDtoListToProductList(List<ProductDto> productDtoList) {
		List<ProductEntity> productList = productDtoList.stream().map(ObjectConverter::productDtoToProduct)
				.collect(Collectors.toList());
		return productList;
	}
}

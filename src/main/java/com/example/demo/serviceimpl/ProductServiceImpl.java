package com.example.demo.serviceimpl;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Locale.Category;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.demo.converters.ObjectConverter;
import com.example.demo.dto.BaseDto;
import com.example.demo.dto.CategoryDto;
import com.example.demo.dto.ProductDto;
import com.example.demo.dto.WrapperDto;
import com.example.demo.entity.CategoryEntity;
import com.example.demo.entity.ProductEntity;
import com.example.demo.enums.ErrorCodeDescription;
import com.example.demo.enums.ProductEnum;
import com.example.demo.exception.RestException;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductService;

import lombok.extern.log4j.Log4j2;
@Log4j2
@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	ProductRepository productRepo;

	/*@Override
	public ProductDto addProduct(ProductDto productDto) {
		ProductDto productDtos = new ProductDto();
		try {
			ProductEntity productEntity = ObjectConverter.productDtoToProduct(productDto);
			Date date = new Date();
			productEntity.setCreatedDate(date);
			productEntity.setModifiedDate(date);
			ProductEntity savedProduct = productRepo.save(productEntity);
			productDtos = ObjectConverter.productToProductDto(savedProduct);
		} catch (Exception exception) {
			exception.printStackTrace();
			productDtos.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
			productDtos.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
		}
		return productDtos;
	}
	*/
	
	
	@Override
	public ProductDto addProduct(ProductDto productDto) {

	    ProductDto response = new ProductDto();

	    try {
	        // 1. Validate input
	        validateProduct(productDto);

	        // 2. Convert DTO → Entity
	        ProductEntity productEntity =
	                ObjectConverter.productDtoToProduct(productDto);

	        Date now = new Date();
	        productEntity.setCreatedDate(now);
	        productEntity.setModifiedDate(now);

	        // 3. Save entity
	        ProductEntity savedProduct = productRepo.save(productEntity);

	        // 4. Convert Entity → DTO
	        response = ObjectConverter.productToProductDto(savedProduct);
	        response.setStatusCode(ErrorCodeDescription.SUCCESS.getErrorCode());
	        response.setErrorDescription("Product created successfully");
	        response.setStatusCode(0);

	    }
	    catch (RestException ex) {
	        response.setStatusCode(ex.getErrorCodeDescription().getErrorCode());
	        response.setErrorDescription(ex.getMessage());
	    }
	    catch (DataAccessException dae) {
	        response.setStatusCode(ErrorCodeDescription.ERROR_DATABASE.getErrorCode());
	        response.setErrorDescription("Database error while saving product");
	        log.error("Database error in addProduct()", dae);
	    }
	    catch (Exception ex) {
	        response.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
	        response.setErrorDescription(
	                ErrorCodeDescription.ERROR_GENERIC.getErrorDescription()
	        );
	        log.error("Unexpected error in addProduct()", ex);
	    }

	    return response;
	}

	public void validateProduct(ProductDto productDto) throws RestException{

	    if (productDto == null) {
	        throw new RestException(ErrorCodeDescription.ERROR_PRODCUT_DATA_IS_NULL,"Product data must not be null");

	    }

	    if (productDto.getName() == null || productDto.getName().trim().isEmpty()) {
	        throw new RestException(ErrorCodeDescription.ERROR_PRODCUT_NAME_IS_EMPTY,"Product name is required");
	    }

	    if (productDto.getPrice() == null || productDto.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
	        throw new RestException(ErrorCodeDescription.ERROR_PRODCUT_PRICE_IS_SHOULD_BE_GREATER_THAN_ZERO,"Product price must be greater than zero");
	    }

	    if (productDto.getCreatedBy() == null || productDto.getCreatedBy().trim().isEmpty()) {
	        throw new RestException(ErrorCodeDescription.ERROR_CREATED_BY_IS_NULL,"CreatedBy is required");
	    }
	}

	
	
	@Override
	public ProductDto createProduct(ProductDto productDto) {

	    // Initialize response object
	    ProductDto response = new ProductDto();

	    try {
	        
	        ProductEntity product = ObjectConverter.productDtoToProduct(productDto);
	        ProductEntity saved = productRepo.save(product);
	        response = ObjectConverter.productToProductDto(saved);
	        response.setStatusCode(ErrorCodeDescription.SUCCESS.getErrorCode());
	        response.setErrorDescription("Product created successfully");

	    } catch (IllegalArgumentException e) {
	        response.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
	        response.setErrorDescription("Invalid product status value");

	    } catch (Exception e) {
	        e.printStackTrace(); // log stack trace
	        response.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
	        response.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
	    }

	    // Return the response DTO
	    return response;
	}

	
	
 
	@Override
	public ProductDto editProduct(ProductDto productDto) {
		ProductDto productDtos = new ProductDto();
		try {

		} catch (Exception exception) {
			exception.printStackTrace();
			productDtos.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
			productDtos.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
		}
		return productDtos;
	}
	
	

	@Override
	public ProductDto updateStock(Long id, Integer stock) {

	    ProductDto response = new ProductDto();

	    try {
	        
	        if (id == null || id <= 0) {
	            throw new RestException(ErrorCodeDescription.ERROR_INVALID_ID,"Invalid product id");
	        }
	       

	        if (stock == null || stock < 0) {
	            throw new RestException(ErrorCodeDescription.ERROR_STOCK_MUST_NOT_BE_ZERO,"Stock must be zero or greater");
	        }
	        

	        // 2. Fetch product
	        ProductEntity product = productRepo.findById(id)
	                .orElseThrow(() -> new RestException(
	                        ErrorCodeDescription.ERROR_NOT_FOUND,
	                        "Product not found with id: " + id
	                ));

	        // 3. Update stock
	        product.setStock(stock);
	        product.setModifiedDate(new Date());

	        // 4. Save
	        ProductEntity savedProduct = productRepo.save(product);

	        // 5. Convert response
	        response = ObjectConverter.productToProductDto(savedProduct);
	        response.setStatusCode(ErrorCodeDescription.SUCCESS.getErrorCode());
	        response.setErrorDescription("Stock updated successfully");
	        response.setStatusCode(0);

	    }
	    catch (IllegalArgumentException ex) {
	        response.setStatusCode(ErrorCodeDescription.ERROR_VALIDATION.getErrorCode());
	        response.setErrorDescription(ex.getMessage());
	    }
	    catch (RuntimeException ex) { // product not found
	        response.setStatusCode(ErrorCodeDescription.ERROR_NOT_FOUND.getErrorCode());
	        response.setErrorDescription(ex.getMessage());
	    }
	    catch (Exception ex) {
	        response.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
	        response.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
	        // log.error("Error updating stock", ex);
	    }

	    return response;
	}



	
	    @Override
	    public WrapperDto getAllProducts(int page, int size) {
	        WrapperDto wrapperDto = new WrapperDto();
	        try {
	            Pageable pageable = PageRequest.of(page, size);
	            Page<ProductEntity> productPage = productRepo.findAll(pageable);

	            List<ProductDto> productDtoList = productPage.stream()
	                    .map(ObjectConverter::productToProductDto)
	                    .collect(Collectors.toList());

	            wrapperDto.setProductDtoList(productDtoList); // List<ProductDto>
	            wrapperDto.setTotalRecords(productPage.getTotalElements()); // long
	            wrapperDto.setPageNumber(productPage.getNumber()); // int
	            wrapperDto.setPageSize(productPage.getSize()); // int
	            wrapperDto.setTotalPages(productPage.getTotalPages()); // int
	            wrapperDto.setStatusCode(ErrorCodeDescription.SUCCESS.getErrorCode());
	            wrapperDto.setErrorDescription("Success");
	            wrapperDto.setStatusCode(0);

	        } catch (Exception exception) {
	            exception.printStackTrace();
	            wrapperDto.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
	            wrapperDto.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
	        }
	        return wrapperDto;
	    }



	@Override
	public BaseDto deleteProduct(ProductDto productDto) {
		BaseDto baseDto = new BaseDto();
		try {

		} catch (Exception exception) {
			exception.printStackTrace();
			baseDto.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
			baseDto.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
		}
		return baseDto;
	}

	@Override
	public ProductDto viewProduct(ProductDto productDto) {
		ProductDto productDtos = new ProductDto();
		try {

		} catch (Exception exception) {
			exception.printStackTrace();
			productDtos.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
			productDtos.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
		}
		return productDtos;
	}


	@Override
	public WrapperDto getAllProducts() {
		// TODO Auto-generated method stub
		return null;
	}

}

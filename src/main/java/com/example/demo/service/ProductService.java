package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.dto.BaseDto;
import com.example.demo.dto.ProductDto;
import com.example.demo.dto.WrapperDto;

@Service
public interface ProductService {

	public ProductDto addProduct(ProductDto productDto);

	public ProductDto editProduct(ProductDto productDto);

	public WrapperDto getAllProducts();

	public BaseDto deleteProduct(ProductDto productDto);

	public ProductDto viewProduct(ProductDto productDto);

	public ProductDto createProduct(ProductDto productDto);

	public ProductDto updateStock(Long id, Integer stock);

	public WrapperDto getAllProducts(int page, int size);

}

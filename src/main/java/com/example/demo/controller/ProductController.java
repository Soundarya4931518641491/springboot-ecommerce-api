package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.BaseDto;
import com.example.demo.dto.ProductDto;
import com.example.demo.dto.WrapperDto;
import com.example.demo.service.ProductService;

@RestController
@RequestMapping(value = "/product")
public class ProductController {

	@Autowired
	ProductService productService;

	@PostMapping(value = "/add")
	public ProductDto addProduct(@RequestBody ProductDto productDto) {
		ProductDto product = productService.addProduct(productDto);
		return product;
	}

	
	
	    @PutMapping("/{id}")
	    public ResponseEntity<ProductDto> updateStock(
	            @PathVariable("id") Long id,
	            @RequestParam("stock") Integer stock) {

	        ProductDto updatedProduct = productService.updateStock(id, stock);
	        return ResponseEntity.ok(updatedProduct);
	    }
	


	@GetMapping(value = "/getall")
	public WrapperDto getAllProducts() {
		WrapperDto wrapperDto = productService.getAllProducts();
		return wrapperDto;
	}

	@GetMapping(value = "/getList")
	public ResponseEntity<WrapperDto> getAllProducts(
	        @RequestParam("page") int page,
	        @RequestParam("size") int size
	       ) {

	    WrapperDto response = productService.getAllProducts(page, size);
	    return ResponseEntity.ok(response);
	}

	
	@PostMapping(value = "/delete")
	public BaseDto deleteProduct(@RequestBody ProductDto productDto) {
		BaseDto baseDto = productService.deleteProduct(productDto);
		return baseDto;
	}

	@PostMapping(value = "/view")
	public ProductDto viewProduct(@RequestBody ProductDto productDto) {
		ProductDto product = productService.viewProduct(productDto);
		return product;
	}
	
	@PostMapping(value = "/edit")
	public ProductDto editProduct(@RequestBody ProductDto productDto) {
		ProductDto product = productService.editProduct(productDto);
		return product;
	}
}

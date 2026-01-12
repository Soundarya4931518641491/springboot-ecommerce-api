package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.dto.BaseDto;
import com.example.demo.dto.CategoryDto;
import com.example.demo.dto.WrapperDto;

@Service
public interface CategoryService {
	
	public CategoryDto addCategory(CategoryDto categoryDto);
	
	public CategoryDto editCategory(CategoryDto categoryDto);
	
	public WrapperDto getAllCategory();
	
	public BaseDto deleteCategory(CategoryDto categoryDto);
	
	public CategoryDto getOneCategory(CategoryDto categoryDto);
	
}

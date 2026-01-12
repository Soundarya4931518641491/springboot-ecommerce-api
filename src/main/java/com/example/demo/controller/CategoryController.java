package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.BaseDto;
import com.example.demo.dto.CategoryDto;
import com.example.demo.dto.WrapperDto;
import com.example.demo.service.CategoryService;

@RestController
@RequestMapping(value = "/category")
public class CategoryController {
	
	@Autowired
	CategoryService categoryService;
	
	@PostMapping(value = "/add")
	public CategoryDto addCategory(@RequestBody CategoryDto categoryDto) {
		CategoryDto category = categoryService.addCategory(categoryDto);
		return category;
	}
	
	@PostMapping(value = "/edit")
	public CategoryDto editCategory(@RequestBody CategoryDto categoryDto) {
		CategoryDto category  = categoryService.editCategory(categoryDto);
		return category;
	}
	
	@GetMapping(value = "/getall")
	public WrapperDto getAllCategory() {
		WrapperDto wrapperDto = categoryService.getAllCategory();
		return wrapperDto;
	}
	
	@PostMapping(value = "/delete")
	public BaseDto deleteCategory(@RequestBody CategoryDto categoryDto) {
		BaseDto baseDto = categoryService.deleteCategory(categoryDto);
		return baseDto;
	}

	@PostMapping(value = "/view")
	public CategoryDto getOneCategory(@RequestBody CategoryDto categoryDto) {
		CategoryDto category = categoryService.getOneCategory(categoryDto);
		return category;
	}
}

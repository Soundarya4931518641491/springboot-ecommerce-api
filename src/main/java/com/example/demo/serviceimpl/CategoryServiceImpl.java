package com.example.demo.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.converters.ObjectConverter;
import com.example.demo.dto.BaseDto;
import com.example.demo.dto.CategoryDto;
import com.example.demo.dto.WrapperDto;
import com.example.demo.entity.CategoryEntity;
import com.example.demo.enums.ErrorCodeDescription;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.service.CategoryService;

import lombok.extern.log4j.Log4j2;

@Log4j2
@Service
public class CategoryServiceImpl implements CategoryService {

	@Autowired
	CategoryRepository categoryRepo;

	@Override
	public CategoryDto addCategory(CategoryDto categoryDto) {
		CategoryDto categoryDtos = new CategoryDto();
		try {
			CategoryEntity category = ObjectConverter.categoryDtoToCategory(categoryDto);
			CategoryEntity savedCategory = categoryRepo.save(category);
			categoryDtos = ObjectConverter.categoryToCategoryDto(savedCategory);
		} catch (Exception exception) {
			exception.printStackTrace();
			categoryDtos.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
			categoryDtos.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
		}
		return categoryDtos;
	}

	@Override
	public CategoryDto editCategory(CategoryDto categoryDto) {
		CategoryDto categoryDtos = new CategoryDto();
		try {
			CategoryEntity existingCategory = categoryRepo.findById(categoryDto.getId()).orElse(null);
			if (existingCategory != null) {
				existingCategory = ObjectConverter.categoryDtoToCategory(categoryDto);
				CategoryEntity updatedCategory = categoryRepo.save(existingCategory);
				categoryDtos = ObjectConverter.categoryToCategoryDto(updatedCategory);
			}
		} catch (Exception exception) {
			exception.printStackTrace();
			categoryDtos.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
			categoryDtos.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
		}
		return categoryDtos;
	}

	@Override
	public WrapperDto getAllCategory() {
		WrapperDto wrapperDto = new WrapperDto();
		try {
			List<CategoryEntity> categortList = categoryRepo.findAll();
			List<CategoryDto> categoryDtoList = ObjectConverter.categoryListToCategoryDtoList(categortList);
			wrapperDto.setCategoryDtoList(categoryDtoList);
			wrapperDto.setCount(categoryDtoList.size());
		} catch (Exception exception) {
			exception.printStackTrace();
			wrapperDto.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
			wrapperDto.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
		}
		return wrapperDto;
	}

	@Override
	public BaseDto deleteCategory(CategoryDto categoryDto) {
		BaseDto baseDto = new BaseDto();
		try {
			Boolean category = categoryRepo.existsById(categoryDto.getId());
			if (category) {
				categoryRepo.deleteById(categoryDto.getId());
				baseDto.setStatusCode(ErrorCodeDescription.STATUS_CATEGORY_DELETED.getErrorCode());
				baseDto.setErrorDescription(ErrorCodeDescription.STATUS_CATEGORY_DELETED.getErrorDescription());
			} else {
				baseDto.setStatusCode(ErrorCodeDescription.ERROR_INVALID_CATEGORY.getErrorCode());
				baseDto.setErrorDescription(ErrorCodeDescription.ERROR_INVALID_CATEGORY.getErrorDescription());
			}
		} catch (Exception exception) {
			exception.printStackTrace();
			baseDto.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
			baseDto.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
		}
		return baseDto;
	}

	@Override
	public CategoryDto getOneCategory(CategoryDto categoryDto) {
		CategoryDto categoryDtos = new CategoryDto();
		try {
			System.out.println(categoryDto.getId());
			CategoryEntity category = categoryRepo.findById(categoryDto.getId()).orElse(null);
			if (category != null) {
				categoryDtos = ObjectConverter.categoryToCategoryDto(category);
			} else {
				categoryDtos.setStatusCode(ErrorCodeDescription.ERROR_INVALID_CATEGORY.getErrorCode());
				categoryDtos.setErrorDescription(ErrorCodeDescription.ERROR_INVALID_CATEGORY.getErrorDescription());
			}
		} catch (Exception exception) {
			exception.printStackTrace();
			categoryDtos.setStatusCode(ErrorCodeDescription.ERROR_GENERIC.getErrorCode());
			categoryDtos.setErrorDescription(ErrorCodeDescription.ERROR_GENERIC.getErrorDescription());
		}
		return categoryDtos;
	}

}

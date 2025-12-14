package com.example.MyExpenseTracker.service;

import com.example.MyExpenseTracker.dtos.requestdto.CategoryRequestDto;
import com.example.MyExpenseTracker.dtos.responsedto.CategoryResponseDto;

import java.util.List;

public interface CategoryService {

    CategoryResponseDto createCategory(CategoryRequestDto dto);

    CategoryResponseDto getCategoryById(Long id);

    List<CategoryResponseDto> getAllCategories(Long userId);

    CategoryResponseDto updateCategory(Long id, CategoryRequestDto dto);

    void deleteCategory(Long id);
}

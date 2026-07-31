package com.ecom.producrservice.Service;

import com.ecom.producrservice.DTOs.CategoryRequestDto;
import com.ecom.producrservice.DTOs.CategoryResponseDto;

import java.util.List;
import java.util.UUID;

public interface CategoryService {
    CategoryResponseDto createCategory(CategoryRequestDto requestDto);
    CategoryResponseDto getCategoryById(UUID categoryId);
    List<CategoryResponseDto> getAllCategories();
    CategoryResponseDto updateCategory(UUID categoryId, CategoryRequestDto requestDto);
    void deleteCategory(UUID categoryId);
}

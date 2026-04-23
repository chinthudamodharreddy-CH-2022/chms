package com.internal.chms.services;

import com.internal.chms.payloads.CategoryDto;

import java.util.List;

public interface CategoryService {
    public CategoryDto createCategory(CategoryDto categoryDto);

    public CategoryDto updateCategory(CategoryDto categoryDto, int categoryId);

    public CategoryDto getCategory(int categoryId);

    public List<CategoryDto> getAllCategories();

    public void deleteCategory(int id);

}

package com.example.OnlineCourse.services;

import com.example.OnlineCourse.dtos.category.CategoryCreateDto;
import com.example.OnlineCourse.dtos.category.CategoryDashboardDto;
import com.example.OnlineCourse.dtos.category.CategoryUpdateDto;
import com.example.OnlineCourse.models.Category;

import java.util.List;

public interface CategoryService {
    boolean createCategory(CategoryCreateDto categoryCreate);
    boolean updateCategory(Long id,CategoryUpdateDto categoryUpdate);
    List<CategoryDashboardDto> getAllCategories();
    Category getCategoryById(long id);
    boolean deleteCategoryById(long id);

}

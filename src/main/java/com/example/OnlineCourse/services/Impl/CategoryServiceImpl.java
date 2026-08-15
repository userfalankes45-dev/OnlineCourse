package com.example.OnlineCourse.services.Impl;

import com.example.OnlineCourse.dtos.category.CategoryCreateDto;
import com.example.OnlineCourse.dtos.category.CategoryDashboardDto;
import com.example.OnlineCourse.dtos.category.CategoryUpdateDto;
import com.example.OnlineCourse.helpers.SeoHelper;
import com.example.OnlineCourse.models.Category;
import com.example.OnlineCourse.repository.CategoryRepository;
import com.example.OnlineCourse.repository.CourseRepository;
import com.example.OnlineCourse.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor

public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CourseRepository courseRepository;

    @Override
    public boolean createCategory(CategoryCreateDto categoryCreate) {
        try {
            Category category = new Category();
            category.setName(categoryCreate.getName());
            categoryRepository.save(category);

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }






    @Override
    public boolean updateCategory(Long id,CategoryUpdateDto categoryUpdate) {
        try {
            Category category =categoryRepository.findById(id).orElseThrow();
            category.setName(categoryUpdate.getName());
            categoryRepository.save(category);
        }catch (Exception e){
            e.printStackTrace();
        }




        return false;
    }

    @Override
    public List<CategoryDashboardDto> getAllCategories() {
        return categoryRepository.findAll().stream().map(category -> {
            CategoryDashboardDto dto = new CategoryDashboardDto();
            dto.setId(category.getId());
            dto.setName(category.getName());
            dto.setSlug(category.getSlug());
            dto.setCourseCount(courseRepository.countByCategoryId(category.getId()));
            return dto;
        }).toList();

    }

    @Override
    public Category getCategoryById(long id) {
        return categoryRepository.findById(id).orElseThrow();
    }

    @Override
    public boolean deleteCategoryById(long id) {

        try {
            Category category = categoryRepository.findById(id).orElseThrow();
            categoryRepository.delete(category);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}




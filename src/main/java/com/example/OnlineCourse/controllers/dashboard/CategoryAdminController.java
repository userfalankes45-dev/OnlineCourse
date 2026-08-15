package com.example.OnlineCourse.controllers.dashboard;

import com.example.OnlineCourse.dtos.category.CategoryCreateDto;
import com.example.OnlineCourse.dtos.category.CategoryUpdateDto;
import com.example.OnlineCourse.services.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class CategoryAdminController {

    private final CategoryService categoryService;


    @GetMapping("/course-categories")
    public String getAllCategories(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/category/index.html";
    }

    @GetMapping("/course-create")
    public String createCategory() {
        return "admin/category/create.html";
    }
    @PostMapping("/categories/create")
    public String createCategory(CategoryCreateDto categoryCreate) {
        categoryService.createCategory(categoryCreate);
        return "redirect:/dashboard/course-categories";
    }

    @GetMapping("/course-update/{id}")
    public String updateCategory(@PathVariable long id, Model model) {
        model.addAttribute("category", categoryService.getCategoryById(id));
        return "admin/category/update.html";
    }
    @PostMapping("/course-update/{id}")
    public String updateCategory(@PathVariable long id, CategoryUpdateDto categoryUpdate) {
        categoryService.updateCategory(id, categoryUpdate);
        return "redirect:/dashboard/course-categories";
    }


    @GetMapping("/course-delete/{id}")
    public String deleteCategory(@PathVariable long id) {
        categoryService.deleteCategoryById(id);
        return "redirect:/dashboard/course-categories";
    }
}

package com.example.OnlineCourse.controllers.dashboard;

import com.example.OnlineCourse.dtos.course.CourseCreateDto;
import com.example.OnlineCourse.dtos.course.CourseDashboardDto;
import com.example.OnlineCourse.dtos.course.CourseUpdateDto;
import com.example.OnlineCourse.repository.CategoryRepository;
import com.example.OnlineCourse.repository.UserRepository;
import com.example.OnlineCourse.services.CourseService;
import com.example.OnlineCourse.services.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/dashboard/courses")
@RequiredArgsConstructor
public class CourseAdminController {

    private final CourseService courseService;
    private final TeacherService teacherService;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    @GetMapping
    public String getAll(Model model) {
        List<CourseDashboardDto> courseDashboardDtoList = courseService.getDashboardCourses();
        model.addAttribute("courses", courseDashboardDtoList);
        return "admin/course/index.html";
    }

    @GetMapping("/create")
    public String getCourse(Model model) {
        model.addAttribute("course", new CourseCreateDto());
        model.addAttribute("teachers", teacherService.getDashboardTeachers());
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("teacherAccounts", userRepository.findByRoles_Name("ROLE_TEACHER"));
        return "admin/course/create.html";
    }

    @PostMapping("/create")
    public String createCourse(CourseCreateDto courseCreate) {
        courseService.createCourse(courseCreate);
        return "redirect:/dashboard/courses";
    }
    @GetMapping("/{id}")
    public String getCourseDetail(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseService.getCourseById(id));
        return "admin/course/view.html";

    }

    @GetMapping("/update/{id}")
    public String getUpdateCourse(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseService.getCourseById(id));
        model.addAttribute("teachers", teacherService.getDashboardTeachers());
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("teacherAccounts", userRepository.findByRoles_Name("ROLE_TEACHER"));
        return "admin/course/update.html";
    }
    @PostMapping("/update/{id}")
    public String updateCourse(@PathVariable Long id, CourseUpdateDto courseUpdate) {
        courseService.updateCourse(id, courseUpdate);
        return "redirect:/dashboard/courses";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        boolean deleted = courseService.deleteCourseById(id);

        if (deleted) {
            redirectAttributes.addFlashAttribute("successMessage", "Kurs uğurla silindi");
        } else {
            redirectAttributes.addFlashAttribute("errorMessage", "Kurs silinmədi — konsolda xəta detallarına bax");
        }

        return "redirect:/dashboard/courses";
    }

}
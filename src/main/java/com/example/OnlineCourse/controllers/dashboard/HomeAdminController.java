package com.example.OnlineCourse.controllers.dashboard;

import com.example.OnlineCourse.models.Course;
import com.example.OnlineCourse.models.Home;
import com.example.OnlineCourse.models.Teacher;
import com.example.OnlineCourse.repository.CourseRepository;
import com.example.OnlineCourse.repository.HomeRepository;
import com.example.OnlineCourse.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequiredArgsConstructor
@RequestMapping("/dashboard/settings/homepage")
public class HomeAdminController {
    private final HomeRepository homeRepository;
    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    @GetMapping
    public String homepage(Model model) {
        Home home=homeRepository.findById(1L).orElse(new Home());
        model.addAttribute("home",home);
        model.addAttribute("courses",courseRepository.findAllByActiveTrue());
        model.addAttribute("teachers",teacherRepository.findAllByActiveTrue());
        return "admin/settings/homepage";
    }
    @PostMapping
    public String saveHomepageSettings(@RequestParam(required = false) Long courseId,
                                       @RequestParam(required = false) List<Long> teacherIds) {

        Home home = homeRepository.findById(1L).orElse(new Home());

        if (courseId != null) {
            Course course = courseRepository.findById(courseId).orElseThrow();
            home.setFeaturedCourse(course);
        }

        if (teacherIds != null && !teacherIds.isEmpty()) {
            List<Teacher> teachers = teacherRepository.findAllById(teacherIds);
            home.setFeaturedTeachers(teachers);
        } else {
            home.setFeaturedTeachers(new ArrayList<>());
        }

        homeRepository.save(home);

        return "redirect:/dashboard/settings/homepage";
    }


}
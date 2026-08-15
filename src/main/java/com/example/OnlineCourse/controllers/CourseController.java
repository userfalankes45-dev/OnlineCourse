package com.example.OnlineCourse.controllers;


import com.example.OnlineCourse.models.Course;
import com.example.OnlineCourse.models.Home;
import com.example.OnlineCourse.repository.CertificateRepository;
import com.example.OnlineCourse.repository.HomeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class CourseController {

    private final HomeRepository homeRepository;
    private final CertificateRepository certificateRepository;

    @GetMapping("/course")
    public String showCourse(Model model) {
        Home home = homeRepository.findById(1L).orElse(null);
        Course course = home != null ? home.getFeaturedCourse() : null;

        model.addAttribute("course", course);

        if (course != null) {
            model.addAttribute("certificateCount", certificateRepository.countByCourseId(course.getId()));
        }

        return "course/detail.html";
    }

    @GetMapping("/course1")
    public String showCoursePage1() {
        return "course/course.html";
    }

    @GetMapping("/course2")
    public String showCoursePage3() {
        return "/course/course3.html";
    }
}
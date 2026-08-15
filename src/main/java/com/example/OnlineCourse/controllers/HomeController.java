package com.example.OnlineCourse.controllers;

import com.example.OnlineCourse.models.Home;
import com.example.OnlineCourse.repository.CourseRepository;
import com.example.OnlineCourse.repository.HomeRepository;
import com.example.OnlineCourse.repository.UserRepository;
import com.example.OnlineCourse.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;
import java.util.Collections;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    private final HomeRepository homeRepository;
    private final UserService userService;

    @GetMapping
    public String home(Model model, Principal principal) {
        long courseCount = courseRepository.count();
        long studentCount = userRepository.count();

        model.addAttribute("courseCount", courseCount);
        model.addAttribute("studentCount", studentCount);

        Home home = homeRepository.findById(1L).orElse(null);
        model.addAttribute("homeSettings", home);
        model.addAttribute("courses", courseRepository.findAllByActiveTrue().stream().limit(8).toList());

        model.addAttribute("teachers", home != null ? home.getFeaturedTeachers() : Collections.emptyList());

        if (principal != null) {
            model.addAttribute("userBalance", userService.getBalance(principal.getName()));
        }

        return "index.html";
    }
}
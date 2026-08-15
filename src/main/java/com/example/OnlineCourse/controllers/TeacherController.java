package com.example.OnlineCourse.controllers;

import com.example.OnlineCourse.services.TeacherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor

public class TeacherController {

    private final TeacherService teacherService;

    @GetMapping("/teachers")
    public String getTeachersPage(Model model) {
        model.addAttribute("teachers", teacherService.getDashboardTeachers());
        return "teachers.html";
    }
}

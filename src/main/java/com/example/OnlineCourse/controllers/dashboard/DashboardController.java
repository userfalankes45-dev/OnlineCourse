package com.example.OnlineCourse.controllers.dashboard;


import com.example.OnlineCourse.models.User;
import com.example.OnlineCourse.services.CourseService;
import com.example.OnlineCourse.services.MessageService;
import com.example.OnlineCourse.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

@Controller
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final UserService userService;
    private final CourseService courseService;
    private final MessageService messageService;

    @GetMapping
    public String dashboard(Principal principal, Model model) {

        User currentUser = userService.getUserByEmail(principal.getName());

        boolean isAdmin = currentUser.getRoles().stream()
                .anyMatch(role -> role.getName().equals("ROLE_ADMIN"));

        if (isAdmin) {
            return "admin/index.html";
        }

        // Muellim ucun olan sehifedii
        model.addAttribute("courseCount", courseService.getDashboardCourses().size());
        model.addAttribute("unreadMessages", messageService.countUnread());
        return "admin/teacher-index.html";
    }
    }

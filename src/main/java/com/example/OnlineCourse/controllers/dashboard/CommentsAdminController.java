package com.example.OnlineCourse.controllers.dashboard;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/dashboard/comments")
public class CommentsAdminController {

    @GetMapping
    public String commentsAdmin() {
        return "admin/comments/index.html";
    }
}

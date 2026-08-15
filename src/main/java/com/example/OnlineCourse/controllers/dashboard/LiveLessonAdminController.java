package com.example.OnlineCourse.controllers.dashboard;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/dashboard/live-classes")
public class LiveLessonAdminController {
    @GetMapping
    public String liveLessonAdmin(){
        return "admin/livelesson/index.html";
    }
    @GetMapping("/create")
    public String create(){
        return "admin/livelesson/create.html";
    }

}

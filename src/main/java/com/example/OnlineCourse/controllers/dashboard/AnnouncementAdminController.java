package com.example.OnlineCourse.controllers.dashboard;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/dashboard/notifications")
public class AnnouncementAdminController {

    @GetMapping
    public String notification() {
        return "admin/notifications/index.html";
    }


}

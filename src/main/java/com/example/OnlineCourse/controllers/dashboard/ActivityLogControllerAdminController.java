package com.example.OnlineCourse.controllers.dashboard;

import com.example.OnlineCourse.models.ActivityLog;
import com.example.OnlineCourse.services.ActivityLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/dashboard/activity-log")
@RequiredArgsConstructor
public class ActivityLogControllerAdminController {

    private final ActivityLogService activityLogService;

    @GetMapping
    public String activityLogControllerAdmin(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/login";
        }
        String email = principal.getName();
        List<ActivityLog> logs = activityLogService.getLogsForUser(email);
        model.addAttribute("logs", logs);
        return "admin/activitylog/activitylog";
    }


}

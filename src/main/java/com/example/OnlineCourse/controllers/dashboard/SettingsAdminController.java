package com.example.OnlineCourse.controllers.dashboard;


import com.example.OnlineCourse.dtos.user.ProfileDto;
import com.example.OnlineCourse.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

@Controller
@RequestMapping("/dashboard/settings")
@RequiredArgsConstructor
public class SettingsAdminController {
    private final UserService userService;

    @GetMapping
    public String settingsAdmin() {
        return "admin/settings/index";
    }
    @GetMapping("/payment")
    public String paymentAdmin() {
        return "admin/settings/payment";
    }

    @GetMapping("/profile")
    public String profileAdmin(Model model, Principal principal) {
        String email= principal.getName();
        ProfileDto profileDto=userService.getProfile(email);
        model.addAttribute("profile",profileDto);
        return "admin/settings/profile";
    }
    @PostMapping("/profile")
    public String updateProfile(ProfileDto profileDto, Principal principal) {
        String email= principal.getName();
        userService.updateProfile(email,profileDto);
        return "redirect:/dashboard/settings/profile";
    }

    @GetMapping("/security")
    public String securityAdmin() {
        return "admin/settings/security";
    }
}

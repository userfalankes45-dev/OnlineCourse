package com.example.OnlineCourse.controllers;


import com.example.OnlineCourse.dtos.user.ProfileDto;
import com.example.OnlineCourse.services.AttendanceService;
import com.example.OnlineCourse.services.OrderService;
import com.example.OnlineCourse.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequiredArgsConstructor
public class ProfileController {

    private final OrderService orderService;
    private final UserService userService;
    private final AttendanceService attendanceService;

    @GetMapping("/profile")
    public String profile(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/login";
        }

        ProfileDto profileDto = userService.getProfile(principal.getName());
        model.addAttribute("user", profileDto);
        model.addAttribute("enrolledSubjects", orderService.getEnrolledCourses(principal.getName()));
        model.addAttribute("absences", attendanceService.getAbsences(principal.getName()));
        return "profilee.html";
    }
    @PostMapping("/profile/update")
    public String updateProfile(@ModelAttribute("user") ProfileDto profileDto,
                                Principal principal,
                                RedirectAttributes redirectAttributes) {
        if (principal == null) {
            return "redirect:/login";
        }
        userService.updateProfile(principal.getName(), profileDto);
        redirectAttributes.addFlashAttribute("successMessage", "Hesab məlumatları uğurla yeniləndi");
        return "redirect:/profile#account";
    }
    @PostMapping("/profile/change-password")
    public String changePassword(@RequestParam String currentPassword,
                                 @RequestParam String newPassword,
                                 @RequestParam String confirmPassword,
                                 Principal principal,
                                 RedirectAttributes redirectAttributes) {
        if (principal == null) {
            return "redirect:/login";
        }
        if (!newPassword.equals(confirmPassword)) {
            redirectAttributes.addFlashAttribute("passwordError", "Yeni parollar uyğun gəlmir");
            return "redirect:/profile#password";
        }
        try {
            userService.changePassword(principal.getName(), currentPassword, newPassword);
            redirectAttributes.addFlashAttribute("passwordSuccess", "Parol uğurla yeniləndi");
        } catch (IllegalStateException e) {
            redirectAttributes.addFlashAttribute("passwordError", e.getMessage());
        }
        return "redirect:/profile#password";
    }

}

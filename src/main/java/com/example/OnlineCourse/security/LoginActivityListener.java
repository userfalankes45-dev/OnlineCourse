package com.example.OnlineCourse.security;

import com.example.OnlineCourse.models.User;
import com.example.OnlineCourse.services.ActivityLogService;
import com.example.OnlineCourse.services.EmailService;
import com.example.OnlineCourse.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.security.authentication.event.AuthenticationSuccessEvent;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LoginActivityListener {
    private final ActivityLogService activityLogService;
    private final EmailService emailService;
    private final UserService userService;

    @EventListener
    public void onLoginSuccess(AuthenticationSuccessEvent event) {
        String email = event.getAuthentication().getName();
        activityLogService.log(email, "Login oldu");

        User user = userService.getUserByEmail(email);
        if (user != null) {
            emailService.sendLoginNotification(email, user.getFirstname());
        }
    }
}
package com.example.OnlineCourse.security;

import com.example.OnlineCourse.models.User;
import com.example.OnlineCourse.services.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class TwoFactorAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    private final UserService userService;
    private final SecurityContextRepository securityContextRepository;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
                                        Authentication authentication) throws IOException {

        String email = authentication.getName();
        User user = userService.getUserByEmail(email);

        if (user != null && user.isTwoFactorAuthenticationEnabled()) {
            userService.generateAndSendTwoFactorCode(email);

            HttpSession session = request.getSession();
            session.setAttribute("2FA_PENDING_USER", email);

            SecurityContext emptyContext = SecurityContextHolder.createEmptyContext();
            SecurityContextHolder.setContext(emptyContext);
            securityContextRepository.saveContext(emptyContext, request, response);

            response.sendRedirect("/login/verify-2fa");
            return;
        }

        response.sendRedirect("/home");
    }
}
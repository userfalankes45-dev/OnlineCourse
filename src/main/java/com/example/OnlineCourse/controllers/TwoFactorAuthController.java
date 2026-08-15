package com.example.OnlineCourse.controllers;

import com.example.OnlineCourse.security.CustomUserDetailService;
import com.example.OnlineCourse.services.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class TwoFactorAuthController {

    private final UserService userService;
    private final CustomUserDetailService customUserDetailService;
    private final SecurityContextRepository securityContextRepository;

    @GetMapping("/login/verify-2fa")
    public String showVerifyForm(HttpSession session) {
        String email = (String) session.getAttribute("2FA_PENDING_USER");
        if (email == null) {
            return "redirect:/login";
        }
        return "auth/verify-2fa.html";
    }

    @PostMapping("/login/verify-2fa")
    public String verifyCode(@RequestParam String code,
                             HttpServletRequest request,
                             HttpServletResponse response,
                             Model model) {

        HttpSession session = request.getSession();
        String email = (String) session.getAttribute("2FA_PENDING_USER");
        if (email == null) {
            return "redirect:/login";
        }

        boolean valid = userService.verifyTwoFactorCode(email, code);
        if (!valid) {
            model.addAttribute("error", "Kod yanlışdır və ya vaxtı bitib");
            return "auth/verify-2fa.html";
        }

        UserDetails userDetails = customUserDetailService.loadUserByUsername(email);
        UsernamePasswordAuthenticationToken auth =
                new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(auth);
        SecurityContextHolder.setContext(context);
        securityContextRepository.saveContext(context, request, response);

        session.removeAttribute("2FA_PENDING_USER");

        return "redirect:/home";
    }

    @PostMapping("/login/verify-2fa/resend")
    public String resendCode(HttpSession session, RedirectAttributes redirectAttributes) {
        String email = (String) session.getAttribute("2FA_PENDING_USER");
        if (email == null) {
            return "redirect:/login";
        }
        userService.generateAndSendTwoFactorCode(email);
        redirectAttributes.addFlashAttribute("info", "Yeni kod göndərildi");
        return "redirect:/login/verify-2fa";
    }
}
package com.example.OnlineCourse.controllers;

import com.example.OnlineCourse.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.security.Principal;

@Controller
@RequestMapping("/balance")
@RequiredArgsConstructor
public class BalanceController {

    private final UserService userService;

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public String balance(Model model, Principal principal) {
        model.addAttribute("balance", userService.getBalance(principal.getName()));
        return "balance/topup";
    }

    @PostMapping("/topup")
    @PreAuthorize("isAuthenticated()")
    public String topUp(@RequestParam("amount") BigDecimal amount,
                        @RequestParam(value = "cardNumber", required = false) String cardNumber,
                        @RequestParam(value = "cardExpiry", required = false) String cardExpiry,
                        @RequestParam(value = "cardCvv", required = false) String cardCvv,
                        Principal principal,
                        Model model) {
        String email = principal.getName();

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            model.addAttribute("balance", userService.getBalance(email));
            model.addAttribute("error", "Məbləğ düzgün deyil");
            return "balance/topup";
        }

        userService.topUpBalance(email, amount);

        model.addAttribute("balance", userService.getBalance(email));
        model.addAttribute("success", true);
        model.addAttribute("addedAmount", amount);
        return "balance/topup";
    }
}
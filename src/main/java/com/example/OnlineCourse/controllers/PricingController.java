package com.example.OnlineCourse.controllers;


import com.example.OnlineCourse.services.VipPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping
public class PricingController {

    private final VipPlanService vipPlanService;

    @GetMapping("/pricing")
    public String pricing(Model model){
        model.addAttribute("plans", vipPlanService.getAllVipPlans());
        return "pricing";
    }
}
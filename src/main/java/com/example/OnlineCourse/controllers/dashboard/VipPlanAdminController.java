package com.example.OnlineCourse.controllers.dashboard;

import com.example.OnlineCourse.dtos.vip.VipPlanCreateDto;
import com.example.OnlineCourse.dtos.vip.VipPlanUpdateDto;
import com.example.OnlineCourse.services.VipPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class VipPlanAdminController {

    private final VipPlanService vipPlanService;

    @GetMapping("/vip-plans")
    public String getAllVipPlans(Model model) {
        model.addAttribute("plans", vipPlanService.getAllVipPlans());
        return "admin/vipplan/index.html";
    }

    @GetMapping("/vip-plans/create")
    public String createVipPlanForm() {
        return "admin/vipplan/create.html";
    }

    @PostMapping("/vip-plans/create")
    public String createVipPlan(VipPlanCreateDto createDto) {
        vipPlanService.createVipPlan(createDto);
        return "redirect:/dashboard/vip-plans";
    }

    @GetMapping("/vip-plans/update/{id}")
    public String updateVipPlanForm(@PathVariable long id, Model model) {
        model.addAttribute("plan", vipPlanService.getVipPlanById(id));
        return "admin/vipplan/update.html";
    }

    @PostMapping("/vip-plans/update/{id}")
    public String updateVipPlan(@PathVariable long id, VipPlanUpdateDto updateDto) {
        vipPlanService.updateVipPlan(id, updateDto);
        return "redirect:/dashboard/vip-plans";
    }

    @GetMapping("/vip-plans/delete/{id}")
    public String deleteVipPlan(@PathVariable long id) {
        vipPlanService.deleteVipPlanById(id);
        return "redirect:/dashboard/vip-plans";
    }
}
package com.example.OnlineCourse.controllers.dashboard;


import com.example.OnlineCourse.dtos.payment.PaymentFilterDto;
import com.example.OnlineCourse.services.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/dashboard/payments")
@RequiredArgsConstructor
public class PaymentAdminController {

    private final PaymentService paymentService;

    @GetMapping
    public String paymentAdmin(Model model) {
        model.addAttribute("payments", paymentService.getPayments());
        model.addAttribute("stats", paymentService.getPaymentStats());
        model.addAttribute("monthlyStats", paymentService.getMonthlyStats());
        model.addAttribute("yearlyStats", paymentService.getYearlyStats());
        return "admin/payment/index.html";
    }
    @GetMapping("/filter")
    public String filterPayments(PaymentFilterDto paymentFilter, Model model) {
        model.addAttribute("payments", paymentService.filterPayments(paymentFilter));
        model.addAttribute("stats", paymentService.getPaymentStats());
        model.addAttribute("monthlyStats", paymentService.getMonthlyStats());
        model.addAttribute("yearlyStats", paymentService.getYearlyStats());
        return "admin/payment/index.html";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        paymentService.deletePayment(id);
        return "redirect:/dashboard/payments";
    }
}
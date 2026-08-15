package com.example.OnlineCourse.controllers;

import com.example.OnlineCourse.dtos.basket.BasketUserDto;
import com.example.OnlineCourse.dtos.checkout.CheckoutFormDto;
import com.example.OnlineCourse.dtos.checkout.CheckoutResultDto;
import com.example.OnlineCourse.dtos.vip.VipPlanDashboardDto;
import com.example.OnlineCourse.models.Course;
import com.example.OnlineCourse.models.User;
import com.example.OnlineCourse.services.BasketService;
import com.example.OnlineCourse.services.CourseService;
import com.example.OnlineCourse.services.EmailService;
import com.example.OnlineCourse.services.PaymentService;
import com.example.OnlineCourse.services.UserService;
import com.example.OnlineCourse.services.VipPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/checkout")
@RequiredArgsConstructor
public class CheckoutController {

    private final VipPlanService vipPlanService;
    private final UserService userService;
    private final BasketService basketService;
    private final PaymentService paymentService;
    private final EmailService emailService;
    private final CourseService courseService;

    //  Vip ucun olan asagidakidir

    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public String vipCheckout(@PathVariable("id") Long id, Model model, Principal principal) {
        VipPlanDashboardDto plan = vipPlanService.getVipPlanById(id);
        model.addAttribute("plan", plan);
        model.addAttribute("checkoutForm", new CheckoutFormDto());
        model.addAttribute("balance", userService.getBalance(principal.getName()));
        return "checkout/vip-checkout";
    }

    @PostMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public String confirmVipCheckout(@PathVariable("id") Long id,
                                     @ModelAttribute("checkoutForm") CheckoutFormDto checkoutForm,
                                     Principal principal,
                                     Model model) {
        String email = principal.getName();
        VipPlanDashboardDto plan = vipPlanService.getVipPlanById(id);
        User user = userService.getUserByEmail(email);

        if (!userService.hasSufficientBalance(email, plan.getPrice())) {
            model.addAttribute("plan", plan);
            model.addAttribute("balance", userService.getBalance(email));
            model.addAttribute("insufficientBalance", true);
            return "checkout/vip-checkout";
        }

        userService.deductBalance(email, plan.getPrice());
        userService.activateVip(email, id);

        String buyerName = (checkoutForm.getFullName() != null && !checkoutForm.getFullName().isBlank())
                ? checkoutForm.getFullName()
                : user.getFirstname() + " " + user.getLastname();

        paymentService.createPayment(user.getId(), buyerName, email, plan.getName(), "VIP", plan.getPrice());

        emailService.sendOrderConfirmationEmail(email, buyerName, plan.getName(), plan.getPrice());

        CheckoutResultDto result = CheckoutResultDto.builder()
                .confirmed(true)
                .message("\"" + plan.getName() + "\" planı uğurla aktivləşdirildi!")
                .orderId(id)
                .build();

        model.addAttribute("result", result);
        return "checkout/success";
    }

    // Kurs ucun olan hisse de asagidakidir

    @GetMapping("/course/{id}")
    @PreAuthorize("isAuthenticated()")
    public String courseCheckout(@PathVariable("id") Long id, Model model, Principal principal) {
        Course course = courseService.getCourseById(id);
        BigDecimal finalPrice = course.getDiscountPrice() != null ? course.getDiscountPrice() : course.getPrice();

        model.addAttribute("course", course);
        model.addAttribute("finalPrice", finalPrice);
        model.addAttribute("checkoutForm", new CheckoutFormDto());
        model.addAttribute("balance", userService.getBalance(principal.getName()));
        return "checkout/course-checkout";
    }

    @PostMapping("/course/{id}")
    @PreAuthorize("isAuthenticated()")
    public String confirmCourseCheckout(@PathVariable("id") Long id,
                                        @ModelAttribute("checkoutForm") CheckoutFormDto checkoutForm,
                                        Principal principal,
                                        Model model) {
        String email = principal.getName();
        Course course = courseService.getCourseById(id);
        BigDecimal finalPrice = course.getDiscountPrice() != null ? course.getDiscountPrice() : course.getPrice();
        User user = userService.getUserByEmail(email);

        if (!userService.hasSufficientBalance(email, finalPrice)) {
            model.addAttribute("course", course);
            model.addAttribute("finalPrice", finalPrice);
            model.addAttribute("balance", userService.getBalance(email));
            model.addAttribute("insufficientBalance", true);
            return "checkout/course-checkout";
        }

        userService.deductBalance(email, finalPrice);

        String buyerName = (checkoutForm.getFullName() != null && !checkoutForm.getFullName().isBlank())
                ? checkoutForm.getFullName()
                : user.getFirstname() + " " + user.getLastname();

        paymentService.createPayment(user.getId(), buyerName, email, course.getName(), "Kurs", finalPrice);

        emailService.sendOrderConfirmationEmail(email, buyerName, course.getName(), finalPrice);

        CheckoutResultDto result = CheckoutResultDto.builder()
                .confirmed(true)
                .message("\"" + course.getName() + "\" kursuna uğurla yazıldınız!")
                .orderId(id)
                .build();

        model.addAttribute("result", result);
        return "checkout/success";
    }

    // Sebet ucun olan hisse de asagidakidir

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public String basketCheckout(Model model, Principal principal) {
        List<BasketUserDto> cartItems = basketService.getBasketItems(principal.getName());

        if (cartItems.isEmpty()) {
            return "redirect:/basket";
        }

        BigDecimal totalPrice = cartItems.stream()
                .map(item -> item.getProduct().getFinalPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("totalPrice", totalPrice);
        model.addAttribute("checkoutForm", new CheckoutFormDto());
        model.addAttribute("balance", userService.getBalance(principal.getName()));
        return "checkout/basket-checkout";
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public String confirmBasketCheckout(@ModelAttribute("checkoutForm") CheckoutFormDto checkoutForm,
                                        Principal principal,
                                        Model model) {
        String email = principal.getName();
        User user = userService.getUserByEmail(email);
        List<BasketUserDto> cartItems = basketService.getBasketItems(email);

        if (cartItems.isEmpty()) {
            return "redirect:/basket";
        }

        BigDecimal totalPrice = cartItems.stream()
                .map(item -> item.getProduct().getFinalPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (!userService.hasSufficientBalance(email, totalPrice)) {
            model.addAttribute("cartItems", cartItems);
            model.addAttribute("totalPrice", totalPrice);
            model.addAttribute("balance", userService.getBalance(email));
            model.addAttribute("insufficientBalance", true);
            return "checkout/basket-checkout";
        }

        userService.deductBalance(email, totalPrice);

        String buyerName = (checkoutForm.getFullName() != null && !checkoutForm.getFullName().isBlank())
                ? checkoutForm.getFullName()
                : user.getFirstname() + " " + user.getLastname();

        BigDecimal orderTotal = BigDecimal.ZERO;
        StringBuilder itemNames = new StringBuilder();
        for (BasketUserDto item : cartItems) {
            BigDecimal itemTotal = item.getProduct().getFinalPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
            paymentService.createPayment(user.getId(), buyerName, email, item.getProduct().getName(), "Məhsul", itemTotal);
            orderTotal = orderTotal.add(itemTotal);
            if (itemNames.length() > 0) {
                itemNames.append(", ");
            }
            itemNames.append(item.getProduct().getName());
        }

        emailService.sendOrderConfirmationEmail(email, buyerName, itemNames.toString(), orderTotal);

        basketService.clearCart(email);

        CheckoutResultDto result = CheckoutResultDto.builder()
                .confirmed(true)
                .message("Sifarişiniz uğurla tamamlandı!")
                .orderId(user.getId())
                .build();

        model.addAttribute("result", result);
        return "checkout/success";
    }
}
package com.example.OnlineCourse.controllers;

import com.example.OnlineCourse.dtos.basket.BasketAddDto;
import com.example.OnlineCourse.dtos.basket.BasketUserDto;
import com.example.OnlineCourse.services.BasketService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Controller
@RequestMapping("/basket")
@RequiredArgsConstructor
public class BasketController {

    private final BasketService basketService;

    @GetMapping
    @PreAuthorize("isAuthenticated()")
    public String basket(Model model, Principal principal) {
        String email = principal.getName();
        List<BasketUserDto> cartItems = basketService.getBasketItems(email);

        double subtotal = cartItems.stream()
                .mapToDouble(item -> item.getProduct().getFinalPrice().doubleValue() * item.getQuantity())
                .sum();

        double discount = 0.0;
        double totalPrice = subtotal - discount;
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("subtotal", subtotal);
        model.addAttribute("discount", discount);
        model.addAttribute("totalPrice", totalPrice);

        return "basket/cart";
    }

    @PostMapping("/addToCart")
    @PreAuthorize("isAuthenticated()")
    public String addToCart(BasketAddDto basketAddDto, Principal principal) {
        String email = principal.getName();
        basketService.createBasketItem(basketAddDto, email);
        return "redirect:/basket";
    }

    @GetMapping("/add/{id}")
    @PreAuthorize("isAuthenticated()")
    public String addToCartFromShop(@PathVariable("id") Long id, Principal principal) {
        String email = principal.getName();
        BasketAddDto basketAddDto = BasketAddDto.builder()
                .productId(id)
                .quantity(1)
                .build();
        basketService.createBasketItem(basketAddDto, email);
        return "redirect:/basket";
    }

    @GetMapping("/increase/{id}")
    @PreAuthorize("isAuthenticated()")
    public String increaseQuantity(@PathVariable("id") Long id) {
        basketService.increaseQuantity(id);
        return "redirect:/basket";
    }

    @GetMapping("/decrease/{id}")
    @PreAuthorize("isAuthenticated()")
    public String decreaseQuantity(@PathVariable("id") Long id) {
        basketService.decreaseQuantity(id);
        return "redirect:/basket";
    }

    @GetMapping("/delete/{id}")
    @PreAuthorize("isAuthenticated()")
    public String deleteFromCart(@PathVariable("id") Long id) {
        basketService.deleteBasketItem(id);
        return "redirect:/basket";
    }

    @GetMapping("/clear")
    @PreAuthorize("isAuthenticated()")
    public String clearCart(Principal principal) {
        basketService.clearCart(principal.getName());
        return "redirect:/basket";
    }
}
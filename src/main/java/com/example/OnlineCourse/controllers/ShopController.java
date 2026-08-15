package com.example.OnlineCourse.controllers;

import com.example.OnlineCourse.dtos.shop.ShopProductDto;
import com.example.OnlineCourse.models.Product;
import com.example.OnlineCourse.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class ShopController {

    private final ProductService productService;

    @GetMapping("/shop")
    public String shop(Model model) {
        List<Product> products = productService.getActiveProducts();

        List<ShopProductDto> productDtos = products.stream()
                .map(this::toShopProductDto)
                .toList();

        model.addAttribute("products", productDtos);
        return "shop.html";
    }

    private ShopProductDto toShopProductDto(Product product) {
        BigDecimal price = product.getPrice();
        BigDecimal discountPrice = product.getDiscountPrice();

        BigDecimal displayPrice = discountPrice != null ? discountPrice : price;
        BigDecimal oldPrice = discountPrice != null ? price : null;

        Integer discountPercent = null;
        if (discountPrice != null && price != null && price.compareTo(BigDecimal.ZERO) > 0) {
            BigDecimal diff = price.subtract(discountPrice);
            discountPercent = diff.multiply(BigDecimal.valueOf(100))
                    .divide(price, 0, RoundingMode.HALF_UP)
                    .intValue();
        }

        return ShopProductDto.builder()
                .id(product.getId())
                .title(product.getName())
                .shortDescription(product.getShortDescription())
                .categoryName(product.getCategory() != null ? product.getCategory() : "Tədris Vəsaiti")
                .price(displayPrice)
                .oldPrice(oldPrice)
                .discountPercent(discountPercent)
                .image(product.getImage())
                .build();
    }
}
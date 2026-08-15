package com.example.OnlineCourse.dtos.shop;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ShopProductDto {

        private long id;
        private String title;
        private String shortDescription;
        private String categoryName;
        private BigDecimal price;
        private BigDecimal oldPrice;
        private Integer discountPercent;
        private String image;
    }

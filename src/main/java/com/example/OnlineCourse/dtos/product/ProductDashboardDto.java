package com.example.OnlineCourse.dtos.product;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductDashboardDto {
    private long id;
    private String name;
    private String image;
    private BigDecimal price;
    private BigDecimal discountPrice;
    private String category;
    private int quantity;
    private Boolean active;
    private Integer cashbackPercentage;
}

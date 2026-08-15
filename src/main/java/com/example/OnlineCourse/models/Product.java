package com.example.OnlineCourse.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String shortDescription;
    @Column(columnDefinition = "TEXT")
    private String description;
    @Column(name = "price", precision = 10, scale = 2)
    private BigDecimal price;
    @Column(name = "discount_price", precision = 10, scale = 2)
    private BigDecimal discountPrice;
    private Integer cashbackPercentage;
    private String image;
    private String category;
    private int quantity;
    private Boolean active;
    private LocalDateTime createdDate;
}

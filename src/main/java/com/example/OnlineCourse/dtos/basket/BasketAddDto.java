package com.example.OnlineCourse.dtos.basket;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BasketAddDto {
    private long productId;
    private int quantity;
}

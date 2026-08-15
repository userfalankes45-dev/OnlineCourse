package com.example.OnlineCourse.dtos.checkout;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CheckoutResultDto {
    private boolean confirmed;
    private String message;
    private Long orderId;
}
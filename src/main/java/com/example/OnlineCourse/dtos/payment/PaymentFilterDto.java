package com.example.OnlineCourse.dtos.payment;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentFilterDto {
    private String search;
    private String type;
    private String status;
    private LocalDate date;
}

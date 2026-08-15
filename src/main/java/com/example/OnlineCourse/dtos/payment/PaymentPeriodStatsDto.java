package com.example.OnlineCourse.dtos.payment;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentPeriodStatsDto {
    private String label;
    private BigDecimal vipTotal;
    private BigDecimal productTotal;
    private BigDecimal total;
}
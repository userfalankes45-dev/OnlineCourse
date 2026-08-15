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
public class PaymentStatsDto {
    private BigDecimal totalIncome;
    private BigDecimal vipSales;
    private BigDecimal productSales;
    private BigDecimal failedPayments;
    private Integer vipSaleCount;
    private Integer productSaleCount;
}
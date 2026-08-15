package com.example.OnlineCourse.dtos.payment;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentDashboardDto {
    private Long id;
    private String transactionId;
    private String studentName;
    private String studentEmail;
    private String courseName;
    private String type;
    private BigDecimal amount;
    private LocalDateTime date;
    private String status;
}

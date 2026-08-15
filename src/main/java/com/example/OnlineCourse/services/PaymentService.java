package com.example.OnlineCourse.services;

import com.example.OnlineCourse.dtos.payment.PaymentDashboardDto;
import com.example.OnlineCourse.dtos.payment.PaymentFilterDto;
import com.example.OnlineCourse.dtos.payment.PaymentPeriodStatsDto;
import com.example.OnlineCourse.dtos.payment.PaymentStatsDto;
import com.example.OnlineCourse.models.Payment;

import java.math.BigDecimal;
import java.util.List;

public interface PaymentService {
    List<PaymentDashboardDto> getPayments();
    PaymentStatsDto getPaymentStats();
    List<PaymentDashboardDto> filterPayments(PaymentFilterDto paymentFilter);
    boolean deletePayment(Long id);
    void createPayment(Long studentId, String studentName, String studentEmail, String itemName, String type, BigDecimal amount);
    List<PaymentPeriodStatsDto> getMonthlyStats();
    List<PaymentPeriodStatsDto> getYearlyStats();
}

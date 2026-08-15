package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.models.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}

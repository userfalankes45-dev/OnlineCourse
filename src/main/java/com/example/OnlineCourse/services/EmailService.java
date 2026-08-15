package com.example.OnlineCourse.services;

import com.example.OnlineCourse.dtos.auth.RegisterDto;

import java.math.BigDecimal;

public interface EmailService {

    boolean getConfirmationEmail(String token, RegisterDto registerDto);

    void sendLoginNotification(String email, String firstname);

    void sendVipActivationEmail(String email, String firstname, String planName);

    void sendOrderConfirmationEmail(String email, String firstname, String itemName, BigDecimal price);
    void sendTwoFactorCode(String email, String firstname, String code);
    void sendMessageReply(String toEmail, String recipientName, String originalSubject, String replyContent);
}
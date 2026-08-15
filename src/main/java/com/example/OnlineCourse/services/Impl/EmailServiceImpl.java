package com.example.OnlineCourse.services.Impl;

import com.example.OnlineCourse.dtos.auth.RegisterDto;
import com.example.OnlineCourse.services.EmailService;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    @Override
    public boolean getConfirmationEmail(String token, RegisterDto registerDto) {
        try {
            Context context = new Context();
            context.setVariable("token", token);
            context.setVariable("email", registerDto.getEmail());
            context.setVariable("firstname", registerDto.getFirstname());
            context.setVariable("lastname", registerDto.getLastname());

            String htmlContent = templateEngine.process("email", context);

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setTo(registerDto.getEmail());
            helper.setFrom("fewermarginal@gmail.com");
            helper.setSubject("Qeydiyyatınız təsdiqləndi");
            helper.setText(htmlContent, true);
            mailSender.send(message);
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public void sendLoginNotification(String email, String firstname) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(email);
            message.setFrom("fewermarginal@gmail.com");
            message.setSubject("Uğurla daxil oldunuz");
            message.setText("Salam " + firstname + ",\n\nHesabınıza uğurla daxil oldunuz.\n\nƏgər bu siz deyildinizsə, dərhal bizimlə əlaqə saxlayın.");
            mailSender.send(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void sendVipActivationEmail(String email, String firstname, String planName) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(email);
            message.setFrom("fewermarginal@gmail.com");
            message.setSubject("VIP üzvlük aktivləşdirildi");
            message.setText("Salam " + firstname + ",\n\n\"" + planName + "\" VIP planınız uğurla aktivləşdirildi. Ödənişiniz uğurla keçdi.\n\nTəşəkkür edirik!");
            mailSender.send(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void sendOrderConfirmationEmail(String email, String firstname, String itemName, BigDecimal price) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(email);
            message.setFrom("fewermarginal@gmail.com");
            message.setSubject("Ödəniş uğurla keçdi");
            message.setText("Salam " + firstname + ",\n\n\"" + itemName + "\" üçün ödənişiniz uğurla keçdi (" + price + " AZN).\n\nTəşəkkür edirik!");
            mailSender.send(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void sendTwoFactorCode(String email, String firstname, String code) {

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(email);
            message.setFrom("fewermarginal@gmail.com");
            message.setSubject("Giriş təsdiq kodu");
            message.setText("Salam " + firstname + ",\n\nHesabınıza daxil olmaq üçün təsdiq kodunuz: " + code +
                    "\n\nBu kod 5 dəqiqə ərzində etibarlıdır. Əgər bu siz deyildinizsə, bu email-i nəzərə almayın.");
            mailSender.send(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void sendMessageReply(String toEmail, String recipientName, String originalSubject, String replyContent) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(toEmail);
            message.setFrom("fewermarginal@gmail.com");
            message.setSubject("Cavab: " + (originalSubject != null ? originalSubject : "Mesajınız"));
            message.setText("Salam " + recipientName + ",\n\n" +
                    "Göndərdiyiniz mesaja cavab verildi:\n\n" +
                    replyContent +
                    "\n\n---\nBu, avtomatik göndərilən cavabdır. Sualınız qalırsa, yenidən bizimlə əlaqə saxlaya bilərsiniz.");
            mailSender.send(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
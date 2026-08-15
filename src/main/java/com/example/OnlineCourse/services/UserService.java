package com.example.OnlineCourse.services;

import com.example.OnlineCourse.dtos.auth.RegisterDto;
import com.example.OnlineCourse.dtos.user.ProfileDto;
import com.example.OnlineCourse.models.User;

import java.math.BigDecimal;

public interface UserService {
    void register(RegisterDto registerDto);
    User getUserByEmail(String email);
    void verifyUser(String token);

    ProfileDto getProfile(String email);
    void updateProfile(String email,ProfileDto profileDto);
    void changePassword(String email, String currentPassword, String newPassword);
    void activateVip(String email, Long vipPlanId);
    void generateAndSendTwoFactorCode(String email);
    boolean verifyTwoFactorCode(String email, String code);

    BigDecimal getBalance(String email);
    boolean hasSufficientBalance(String email, BigDecimal amount);
    void deductBalance(String email, BigDecimal amount);
    void topUpBalance(String email, BigDecimal amount);
}

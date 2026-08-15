package com.example.OnlineCourse.services.Impl;

import com.example.OnlineCourse.dtos.auth.RegisterDto;
import com.example.OnlineCourse.dtos.user.ProfileDto;
import com.example.OnlineCourse.models.Role;
import com.example.OnlineCourse.models.User;
import com.example.OnlineCourse.models.VipPlan;
import com.example.OnlineCourse.repository.RoleRepository;
import com.example.OnlineCourse.repository.UserRepository;
import com.example.OnlineCourse.repository.VipPlanRepository;
import com.example.OnlineCourse.services.ActivityLogService;
import com.example.OnlineCourse.services.BasketService;
import com.example.OnlineCourse.services.EmailService;
import com.example.OnlineCourse.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.util.*;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final PasswordEncoder passwordEncoder;
    private final ActivityLogService activityLogService;
    private final UserRepository userRepository;
    private final EmailService emailService;
    private final RoleRepository roleRepository;
    private final VipPlanRepository vipPlanRepository;

    @Override
    public void register(RegisterDto registerDto) {
        User oldUser = userRepository.findByEmail(registerDto.getEmail());
        if (oldUser != null) {
            throw new IllegalStateException("Bu email artıq qeydiyyatdan keçib: " + registerDto.getEmail());
        }
        User user = new User();
        String encodedPassword = passwordEncoder.encode(registerDto.getPassword());
        user.setEmail(registerDto.getEmail());
        user.setPassword(encodedPassword);
        user.setLastname(registerDto.getLastname());
        user.setFirstname(registerDto.getFirstname());
        String activationCode = UUID.randomUUID().toString().replace("-", "");
        user.setConfirmationCode(activationCode);
        Date date = new Date();
        date.setTime(date.getTime() + 1000 * 60 * 60*24);
        user.setConfirmationExpiredCodeDate(date);

        Role userRole = roleRepository.findByName("ROLE_USER");
        List<Role> roles = new ArrayList<>();
        roles.add(userRole);
        user.setRoles(roles);
        user.setTwoFactorAuthenticationEnabled(true);

        userRepository.save(user);
        try {
            emailService.getConfirmationEmail(activationCode,registerDto);
        }catch (Exception e){
        }



    }


    @Override
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public void verifyUser(String token) {
        User findUser = userRepository.findByConfirmationCode(token);
        if (findUser != null && findUser.getConfirmationExpiredCodeDate().after(new Date())) {
            findUser.setConfirmationCode(null);
            findUser.setEnabled(true);
            findUser.setConfirmationExpiredCodeDate(null);
            findUser.setAccountNonExpired(true);
            findUser.setAccountNonLocked(true);
            findUser.setCredentialsNonExpired(true);
            userRepository.save(findUser);

        }
    }

    @Override
    public ProfileDto getProfile(String email) {
        User user = userRepository.findByEmail(email);
        ProfileDto profileDto = new ProfileDto();
        profileDto.setFirstname(user.getFirstname());
        profileDto.setLastname(user.getLastname());
        profileDto.setEmail(user.getEmail());
        profileDto.setPhone(user.getPhone());
        profileDto.setBiography(user.getBiography());
        profileDto.setVipStatus(user.getVipStatus());
        profileDto.setVipEndDate(user.getVipEndDate());
        profileDto.setAvatarUrl(user.getAvatarUrl());
        profileDto.setCashback(user.getCashback());
        profileDto.setBalance(user.getBalance() == null ? java.math.BigDecimal.ZERO : user.getBalance());
        return profileDto;
    }

    @Override
    public void updateProfile(String email, ProfileDto profileDto) {
        User user = userRepository.findByEmail(email);
        user.setFirstname(profileDto.getFirstname());
        user.setLastname(profileDto.getLastname());
        user.setPhone(profileDto.getPhone());
        user.setBiography(profileDto.getBiography());
        userRepository.save(user);
        activityLogService.log(email, "Profil məlumatları yeniləndi");
    }

    @Override
    public void changePassword(String email, String currentPassword, String newPassword) {
        User user = userRepository.findByEmail(email);
        if (!passwordEncoder.matches(currentPassword, user.getPassword())) {
            throw new IllegalStateException("Cari parol yanlışdır");
        }
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        activityLogService.log(email, "Parol yeniləndi");
    }

    @Override
    public void activateVip(String email, Long vipPlanId) {

        User user = userRepository.findByEmail(email);
        VipPlan plan = vipPlanRepository.findById(vipPlanId).orElseThrow();

        Calendar calendar = Calendar.getInstance();
        if (Boolean.TRUE.equals(user.getVipStatus()) && user.getVipEndDate() != null && user.getVipEndDate().after(new Date())) {
            calendar.setTime(user.getVipEndDate());
        } else {
            calendar.setTime(new Date());
        }
        calendar.add(Calendar.MONTH, plan.getDurationInMonths());

        user.setVipStatus(true);
        user.setVipEndDate(calendar.getTime());
        userRepository.save(user);
        activityLogService.log(email, "VIP üzvlük aktivləşdirildi: " + plan.getName());

        emailService.sendVipActivationEmail(email, user.getFirstname(), plan.getName());
    }

    @Override
    public void generateAndSendTwoFactorCode(String email) {
        User user = userRepository.findByEmail(email);
        if (user == null) return;

        String code = String.valueOf(new SecureRandom().nextInt(900000) + 100000);

        user.setTwoFactorAuthenticationSecret(code);
        Date expiry = new Date();
        expiry.setTime(expiry.getTime() + 1000 * 60 * 5);
        user.setTwoFactorAuthenticationExpiredDate(expiry);

        userRepository.save(user);
        emailService.sendTwoFactorCode(user.getEmail(), user.getFirstname(), code);

    }

    @Override
    public boolean verifyTwoFactorCode(String email, String code) {
        User user = userRepository.findByEmail(email);
        if (user == null || user.getTwoFactorAuthenticationSecret() == null) {
            return false;
        }

        boolean codeMatches = user.getTwoFactorAuthenticationSecret().equals(code);
        boolean notExpired = user.getTwoFactorAuthenticationExpiredDate() != null
                && user.getTwoFactorAuthenticationExpiredDate().after(new Date());

        if (codeMatches && notExpired) {
            user.setTwoFactorAuthenticationSecret(null);
            user.setTwoFactorAuthenticationExpiredDate(null);
            userRepository.save(user);
            return true;
        }
        return false;
    }

    @Override
    public BigDecimal getBalance(String email) {
        User user = userRepository.findByEmail(email);
        if (user == null || user.getBalance() == null) {
            return BigDecimal.ZERO;
        }
        return user.getBalance();
    }

    @Override
    public boolean hasSufficientBalance(String email, BigDecimal amount) {
        return getBalance(email).compareTo(amount) >= 0;
    }

    @Override
    public void deductBalance(String email, BigDecimal amount) {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new IllegalStateException("İstifadəçi tapılmadı: " + email);
        }
        BigDecimal currentBalance = user.getBalance() == null ? BigDecimal.ZERO : user.getBalance();
        if (currentBalance.compareTo(amount) < 0) {
            throw new IllegalStateException("Balansda kifayət qədər vəsait yoxdur");
        }
        user.setBalance(currentBalance.subtract(amount));
        userRepository.save(user);
        activityLogService.log(email, "Balansdan ödəniş edildi: " + amount + " ₼");
    }

    @Override
    public void topUpBalance(String email, BigDecimal amount) {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new IllegalStateException("İstifadəçi tapılmadı: " + email);
        }
        BigDecimal currentBalance = user.getBalance() == null ? BigDecimal.ZERO : user.getBalance();
        user.setBalance(currentBalance.add(amount));
        userRepository.save(user);
        activityLogService.log(email, "Balans artırıldı: " + amount + " ₼");
    }

}
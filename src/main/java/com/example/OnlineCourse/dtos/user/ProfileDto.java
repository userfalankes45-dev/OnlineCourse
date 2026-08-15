package com.example.OnlineCourse.dtos.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProfileDto {
    private String firstname;
    private String lastname;
    private String email;
    private String phone;
    private String biography;
    private double cashback;
    private BigDecimal balance;
    private Boolean vipStatus;
    private Date vipEndDate;
    private String avatarUrl;

}
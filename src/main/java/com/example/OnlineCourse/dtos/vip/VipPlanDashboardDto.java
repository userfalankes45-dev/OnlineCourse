package com.example.OnlineCourse.dtos.vip;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VipPlanDashboardDto {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer durationInMonths;
    private boolean fullVideoAccess;
    private boolean hdQuality;
    private boolean mobileAndDesktopSupport;
}

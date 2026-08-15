package com.example.OnlineCourse.services;

import com.example.OnlineCourse.dtos.vip.VipPlanCreateDto;
import com.example.OnlineCourse.dtos.vip.VipPlanDashboardDto;
import com.example.OnlineCourse.dtos.vip.VipPlanUpdateDto;

import java.util.List;

public interface VipPlanService {
    boolean createVipPlan(VipPlanCreateDto vipPlanCreate);
    boolean updateVipPlan(Long id,VipPlanUpdateDto vipPlanUpdate);
    boolean deleteVipPlanById(Long id);
    List<VipPlanDashboardDto> getAllVipPlans();
    VipPlanDashboardDto getVipPlanById(Long id);
}

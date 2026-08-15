package com.example.OnlineCourse.services.Impl;

import com.example.OnlineCourse.dtos.vip.VipPlanCreateDto;
import com.example.OnlineCourse.dtos.vip.VipPlanDashboardDto;
import com.example.OnlineCourse.dtos.vip.VipPlanUpdateDto;
import com.example.OnlineCourse.models.VipPlan;
import com.example.OnlineCourse.repository.VipPlanRepository;
import com.example.OnlineCourse.services.VipPlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VipPlanServiceImpl implements VipPlanService {
    private final VipPlanRepository vipPlanRepository;

    @Override
    public boolean createVipPlan(VipPlanCreateDto vipPlanCreate) {
        try {
            VipPlan vipPlan = new VipPlan();
            vipPlan.setName(vipPlanCreate.getName());
            vipPlan.setDescription(vipPlanCreate.getDescription());
            vipPlan.setPrice(vipPlanCreate.getPrice());
            vipPlan.setDurationInMonths(vipPlanCreate.getDurationInMonths());
            vipPlan.setFullVideoAccess(vipPlanCreate.isFullVideoAccess());
            vipPlan.setHdQuality(vipPlanCreate.isHdQuality());
            vipPlan.setMobileAndDesktopSupport(vipPlanCreate.isMobileAndDesktopSupport());
            vipPlanRepository.save(vipPlan);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean updateVipPlan(Long id, VipPlanUpdateDto vipPlanUpdate) {
        try {
            VipPlan vipPlan = vipPlanRepository.findById(id).orElseThrow();
            vipPlan.setName(vipPlanUpdate.getName());
            vipPlan.setDescription(vipPlanUpdate.getDescription());
            vipPlan.setPrice(vipPlanUpdate.getPrice());
            vipPlan.setDurationInMonths(vipPlanUpdate.getDurationInMonths());
            vipPlan.setFullVideoAccess(vipPlanUpdate.isFullVideoAccess());
            vipPlan.setHdQuality(vipPlanUpdate.isHdQuality());
            vipPlan.setMobileAndDesktopSupport(vipPlanUpdate.isMobileAndDesktopSupport());
            vipPlanRepository.save(vipPlan);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean deleteVipPlanById(Long id) {
        try {
            if (!vipPlanRepository.existsById(id)) {
                return false;
            }
            vipPlanRepository.deleteById(id);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<VipPlanDashboardDto> getAllVipPlans() {
        return vipPlanRepository.findAll().stream()
                .map(this::toDashboardDto)
                .toList();
    }

    @Override
    public VipPlanDashboardDto getVipPlanById(Long id) {
        VipPlan vipPlan = vipPlanRepository.findById(id).orElseThrow();
        return toDashboardDto(vipPlan);
    }

    private VipPlanDashboardDto toDashboardDto(VipPlan vipPlan) {
        VipPlanDashboardDto dto = new VipPlanDashboardDto();
        dto.setId(vipPlan.getId());
        dto.setName(vipPlan.getName());
        dto.setDescription(vipPlan.getDescription());
        dto.setPrice(vipPlan.getPrice());
        dto.setDurationInMonths(vipPlan.getDurationInMonths());
        dto.setFullVideoAccess(vipPlan.isFullVideoAccess());
        dto.setHdQuality(vipPlan.isHdQuality());
        dto.setMobileAndDesktopSupport(vipPlan.isMobileAndDesktopSupport());
        return dto;
    }
}
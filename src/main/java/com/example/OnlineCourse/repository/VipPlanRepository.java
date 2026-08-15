package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.models.VipPlan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VipPlanRepository extends JpaRepository<VipPlan,Long> {
    Optional<VipPlan> findByName(String name);
    boolean existsByName(String name);
}

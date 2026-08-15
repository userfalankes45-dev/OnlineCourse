package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.models.ActivityLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {
    List<ActivityLog> findByUserEmailOrderByCreatedAtDesc(String userEmail);

}

package com.example.OnlineCourse.services.Impl;

import com.example.OnlineCourse.models.ActivityLog;
import com.example.OnlineCourse.repository.ActivityLogRepository;
import com.example.OnlineCourse.services.ActivityLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ActivityLogServiceImpl implements ActivityLogService {

    private final ActivityLogRepository activityLogRepository;
    @Override
    public void log(String userEmail, String action) {
        ActivityLog activityLog = new ActivityLog();
        activityLog.setUserEmail(userEmail);
        activityLog.setAction(action);
        activityLog.setCreatedAt(LocalDateTime.now());
        activityLogRepository.save(activityLog);

    }

    @Override
    public List<ActivityLog> getLogsForUser(String userEmail) {
        return activityLogRepository.findByUserEmailOrderByCreatedAtDesc(userEmail);
    }
}

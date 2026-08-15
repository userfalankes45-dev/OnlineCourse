package com.example.OnlineCourse.services;

import com.example.OnlineCourse.models.ActivityLog;

import java.util.List;

public interface ActivityLogService {
    void log(String userEmail,String action);
    List<ActivityLog> getLogsForUser(String userEmail);
}

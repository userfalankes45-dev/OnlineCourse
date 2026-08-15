package com.example.OnlineCourse.services;

import com.example.OnlineCourse.dtos.attendance.*;

import java.util.List;

public interface AttendanceService {
    List<AbsenceDto> getAbsences(String email);
    List<AttendanceDashboardDto> getDashboardAttendances(String email, boolean isAdmin);

    List<AttendanceCourseDto> getCoursesForAttendance(String email, boolean isAdmin);

    List<AttendanceStudentDto> getEnrolledStudents(Long courseId);

    void createAttendance(AttendanceCreateDto attendanceCreateDto);

    void deleteAttendance(Long id);
}

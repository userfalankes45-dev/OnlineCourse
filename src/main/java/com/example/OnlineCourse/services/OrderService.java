package com.example.OnlineCourse.services;

import com.example.OnlineCourse.dtos.course.EnrolledCourseDto;

import java.util.List;

public interface OrderService {
    List<EnrolledCourseDto> getEnrolledCourses(String email);
}

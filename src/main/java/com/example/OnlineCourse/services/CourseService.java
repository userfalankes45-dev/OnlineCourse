package com.example.OnlineCourse.services;

import com.example.OnlineCourse.dtos.course.CourseCreateDto;
import com.example.OnlineCourse.dtos.course.CourseDashboardDto;
import com.example.OnlineCourse.dtos.course.CourseUpdateDto;
import com.example.OnlineCourse.models.Course;

import java.util.List;

public interface CourseService {
    boolean createCourse(CourseCreateDto courseCreate);
    boolean updateCourse(Long id, CourseUpdateDto courseUpdate);
    List<CourseDashboardDto> getDashboardCourses();
    Course getCourseById(long courseId);
    boolean deleteCourseById(long courseId);
    List<Course> getActiveCourses();
}
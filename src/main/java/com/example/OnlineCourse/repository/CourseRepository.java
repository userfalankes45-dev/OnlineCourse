package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.models.Course;
import com.example.OnlineCourse.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {
    int countByCategoryId(Long id);
    Optional<Course>findByName(String name);
    List<Course> findAllByActiveTrue();
    List<Course> findByTeacher(User teacher);
}

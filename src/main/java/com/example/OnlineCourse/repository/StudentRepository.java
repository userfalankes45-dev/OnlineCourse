package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.models.Course;
import com.example.OnlineCourse.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Long> {

    List<Student> findAllByActiveTrue();
    List<Student> findByCourse(Course course);
    Student findByEmail(String email);
}
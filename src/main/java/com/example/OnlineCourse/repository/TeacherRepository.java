package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.models.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TeacherRepository extends JpaRepository <Teacher, Long> {
    List<Teacher> findAllByActiveTrue();
}

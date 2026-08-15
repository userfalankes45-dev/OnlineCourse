package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.models.Attendance;
import com.example.OnlineCourse.models.Course;
import com.example.OnlineCourse.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByStudentOrderByDateDesc(Student student);
    List<Attendance> findAllByOrderByDateDesc();
    List<Attendance> findByCourseInOrderByDateDesc(List<Course> courses);
    void deleteByCourse(Course course);
}
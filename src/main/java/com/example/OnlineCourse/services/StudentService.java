package com.example.OnlineCourse.services;

import com.example.OnlineCourse.dtos.student.StudentCreateDto;
import com.example.OnlineCourse.dtos.student.StudentDashboardDto;
import com.example.OnlineCourse.dtos.student.StudentUpdateDto;

import java.util.List;

public interface StudentService {
    boolean createStudent(StudentCreateDto studentCreate);
    boolean updateStudent(Long id,StudentUpdateDto studentUpdate);
    List<StudentDashboardDto> getDashboardStudents();
    StudentUpdateDto getUpdateStudent(Long id);
    List<StudentDashboardDto> filterStudents(String keyword,String course,String status);
    long countAllStudents();
    long countActiveStudents();
    boolean deleteStudent(Long id);



}

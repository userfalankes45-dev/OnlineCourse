package com.example.OnlineCourse.services;

import com.example.OnlineCourse.dtos.teacher.TeacherCreateDto;
import com.example.OnlineCourse.dtos.teacher.TeacherDashboardDto;
import com.example.OnlineCourse.dtos.teacher.TeacherUpdateDto;
import com.example.OnlineCourse.models.Teacher;

import java.util.List;

public interface TeacherService {
    boolean createTeacher(TeacherCreateDto teacherCreate);
    boolean updateTeacher(Long id, TeacherUpdateDto teacherUpdate);
    List<TeacherDashboardDto> getDashboardTeachers();

    TeacherUpdateDto getUpdatedTeacher(Long id);
    Teacher getTeacherById(Long id);

    boolean deleteTeacher(Long id);
}

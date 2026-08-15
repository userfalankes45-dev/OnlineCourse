package com.example.OnlineCourse.services.Impl;

import com.example.OnlineCourse.dtos.attendance.*;
import com.example.OnlineCourse.models.Attendance;
import com.example.OnlineCourse.models.Course;
import com.example.OnlineCourse.models.Student;
import com.example.OnlineCourse.models.User;
import com.example.OnlineCourse.repository.AttendanceRepository;
import com.example.OnlineCourse.repository.CourseRepository;
import com.example.OnlineCourse.repository.StudentRepository;
import com.example.OnlineCourse.repository.UserRepository;
import com.example.OnlineCourse.services.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    @Override
    public List<AbsenceDto> getAbsences(String email) {
        Student student = studentRepository.findByEmail(email);
        if (student == null) {
            return List.of();
        }

        List<Attendance> attendances = attendanceRepository.findByStudentOrderByDateDesc(student);

        return attendances.stream().map(a -> {
            AbsenceDto dto = new AbsenceDto();
            dto.setSubjectName(a.getCourse() != null ? a.getCourse().getName() : "");
            dto.setDate(a.getDate());
            dto.setLessonTopic(a.getLessonTopic());
            dto.setExcused(a.isExcused());
            return dto;
        }).toList();
    }

    @Override
    public List<AttendanceDashboardDto> getDashboardAttendances(String email, boolean isAdmin) {
        List<Attendance> attendances;

        if (isAdmin) {
            attendances = attendanceRepository.findAllByOrderByDateDesc();
        } else {
            User teacher = userRepository.findByEmail(email);
            List<Course> myCourses = courseRepository.findByTeacher(teacher);
            attendances = attendanceRepository.findByCourseInOrderByDateDesc(myCourses);
        }

        return attendances.stream().map(a -> {
            AttendanceDashboardDto dto = new AttendanceDashboardDto();
            dto.setId(a.getId());
            dto.setStudentName(a.getStudent() != null ? a.getStudent().getName() + " " + a.getStudent().getSurname() : "");
            dto.setStudentEmail(a.getStudent() != null ? a.getStudent().getEmail() : "");
            dto.setCourseName(a.getCourse() != null ? a.getCourse().getName() : "");
            dto.setDate(a.getDate());
            dto.setLessonTopic(a.getLessonTopic());
            dto.setExcused(a.isExcused());
            dto.setNote(a.getNote());
            return dto;
        }).toList();
    }

    @Override
    public List<AttendanceCourseDto> getCoursesForAttendance(String email, boolean isAdmin) {
        List<Course> courses;

        if (isAdmin) {
            courses = courseRepository.findAll();
        } else {
            User teacher = userRepository.findByEmail(email);
            courses = courseRepository.findByTeacher(teacher);
        }

        return courses.stream().map(c -> new AttendanceCourseDto(c.getId(), c.getName())).toList();
    }

    @Override
    public List<AttendanceStudentDto> getEnrolledStudents(Long courseId) {
        Course course = courseRepository.findById(courseId).orElse(null);
        if (course == null) {
            return List.of();
        }

        List<Student> students = studentRepository.findByCourse(course);

        return students.stream()
                .map(s -> new AttendanceStudentDto(s.getId(), s.getName() + " " + s.getSurname(), s.getEmail()))
                .toList();
    }

    @Override
    public void createAttendance(AttendanceCreateDto attendanceCreateDto) {
        Course course = courseRepository.findById(attendanceCreateDto.getCourseId()).orElse(null);
        Student student = studentRepository.findById(attendanceCreateDto.getStudentId()).orElse(null);

        Attendance attendance = new Attendance();
        attendance.setCourse(course);
        attendance.setStudent(student);
        attendance.setDate(attendanceCreateDto.getDate());
        attendance.setLessonTopic(attendanceCreateDto.getLessonTopic());
        attendance.setExcused(attendanceCreateDto.isExcused());
        attendance.setNote(attendanceCreateDto.getNote());

        attendanceRepository.save(attendance);
    }

    @Override
    public void deleteAttendance(Long id) {
        attendanceRepository.deleteById(id);
    }
}
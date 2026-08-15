package com.example.OnlineCourse.services.Impl;

import com.example.OnlineCourse.dtos.student.StudentCreateDto;
import com.example.OnlineCourse.dtos.student.StudentDashboardDto;
import com.example.OnlineCourse.dtos.student.StudentUpdateDto;
import com.example.OnlineCourse.models.Course;
import com.example.OnlineCourse.models.Student;
import com.example.OnlineCourse.repository.CourseRepository;
import com.example.OnlineCourse.repository.StudentRepository;
import com.example.OnlineCourse.services.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    @Override
    public boolean createStudent(StudentCreateDto studentCreate) {
        try {

            Student student=new Student();
            student.setEmail(studentCreate.getEmail());
            student.setActive(studentCreate.isActive());
            student.setName(studentCreate.getName());
            student.setSurname(studentCreate.getSurname());
            student.setDate(new Date());
            student.setPassword(studentCreate.getPassword());
            student.setPhone(studentCreate.getPhone());
            if(studentCreate.getCourseName() != null && !studentCreate.getCourseName().isBlank()){
                Course course = courseRepository.findByName(studentCreate.getCourseName())
                        .orElseThrow(() -> new RuntimeException("Kurs tapılmadı: " + studentCreate.getCourseName()));
                student.setCourse(course);
            }
            studentRepository.save(student);


            return true;
        }catch (Exception e){
            return false;
        }

    }

    @Override
    public boolean updateStudent(Long id, StudentUpdateDto studentUpdate) {

        try {

            Student student=studentRepository.findById(id).orElseThrow();
            student.setEmail(studentUpdate.getEmail());
            student.setActive(studentUpdate.isActive());
            student.setName(studentUpdate.getName());
            student.setSurname(studentUpdate.getSurname());
            student.setPhone(studentUpdate.getPhone());

            if(studentUpdate.getCourseName() != null && !studentUpdate.getCourseName().isBlank()){
                Course course = courseRepository.findByName(studentUpdate.getCourseName())
                        .orElseThrow(() -> new RuntimeException("Kurs tapılmadı: " + studentUpdate.getCourseName()));
                student.setCourse(course);
            }
            studentRepository.save(student);


            return true;
        }catch (Exception e){
            return false;
        }
    }

    @Override
    public List<StudentDashboardDto> getDashboardStudents() {
        List<Student> studentList=studentRepository.findAllByActiveTrue();
        if(studentList.isEmpty()){
            return List.of();
        }
        List<StudentDashboardDto> studentDashboardDtoList=studentList.stream().map(student -> modelMapper.map(student, StudentDashboardDto.class)).toList();
        return studentDashboardDtoList;
    }

    @Override
    public StudentUpdateDto getUpdateStudent(Long id) {
        Student student=studentRepository.findById(id).orElseThrow();
        StudentUpdateDto studentUpdateDto=modelMapper.map(student, StudentUpdateDto.class);
        return studentUpdateDto;
    }

    @Override
    public List<StudentDashboardDto> filterStudents(String keyword, String course, String status) {
        List<Student> studentList=studentRepository.findAll();

        return studentList.stream().filter(student ->{
            if(keyword ==null || keyword.isBlank()) return true;
            String k=keyword.toLowerCase();
            return (student.getName() !=null && student.getName().toLowerCase().contains(k))
                    || (student.getSurname() !=null && student.getSurname().toLowerCase().contains(k))
                    || (student.getEmail() !=null && student.getEmail().toLowerCase().contains(k))
                    || (student.getPhone() !=null && student.getPhone().toLowerCase().contains(k));
        } )
                .filter(student -> {
                    if(course==null || course.isBlank()) return true;
                    return student.getCourse() != null && course.equals(student.getCourse().getName());

                })
                .filter(student -> {
                    if (status == null || status.isBlank()) return true;
                    boolean isActive = Boolean.parseBoolean(status);
                    return student.isActive() == isActive;
                })
                .map(student -> {
                    StudentDashboardDto dto = new StudentDashboardDto();
                    dto.setId(student.getId());
                    dto.setName(student.getName());
                    dto.setSurname(student.getSurname());
                    dto.setEmail(student.getEmail());
                    dto.setPhone(student.getPhone());
                    dto.setDate(student.getDate());
                    dto.setActive(student.isActive());
                    if (student.getCourse() != null) {
                        dto.setCourseName(student.getCourse().getName());
                    }
                    return dto;
                })
                .toList();


    }

    @Override
    public long countAllStudents() {
        return studentRepository.count();
    }

    @Override
    public long countActiveStudents() {
        return studentRepository.findAllByActiveTrue().size();
    }


    @Override
    public boolean deleteStudent(Long id) {
        try {
            studentRepository.deleteById(id);
            return true;
        }catch (Exception e){
            return false;
        }
    }
}

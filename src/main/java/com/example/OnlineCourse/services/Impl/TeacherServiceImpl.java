package com.example.OnlineCourse.services.Impl;

import com.example.OnlineCourse.dtos.teacher.TeacherCreateDto;
import com.example.OnlineCourse.dtos.teacher.TeacherDashboardDto;
import com.example.OnlineCourse.dtos.teacher.TeacherUpdateDto;
import com.example.OnlineCourse.models.Teacher;
import com.example.OnlineCourse.repository.TeacherRepository;
import com.example.OnlineCourse.services.TeacherService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static groovyjarjarantlr4.v4.gui.GraphicsSupport.saveImage;

@Service
@RequiredArgsConstructor

public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;
    private final ModelMapper modelMapper;

    @Override
    public boolean createTeacher(TeacherCreateDto teacherCreate) {

        try {

            Teacher teacher=new Teacher();
            teacher.setName(teacherCreate.getName());
            teacher.setSurname(teacherCreate.getSurname());
            teacher.setEmail(teacherCreate.getEmail());
            teacher.setPassword(teacherCreate.getPassword());
            teacher.setPhone(teacherCreate.getPhone());
            teacher.setActive(true);
            teacher.setSpecialty(teacherCreate.getSpecialty());
            teacher.setShortDescription(teacherCreate.getShortDescription());

            MultipartFile file = teacherCreate.getImage();
            if (file != null && !file.isEmpty()) {
                teacher.setImage(saveImage(file));
            }
            teacherRepository.save(teacher);


            return true;
        }catch (Exception e){
            return false;

        }






    }

    @Override
    public boolean updateTeacher(Long id, TeacherUpdateDto teacherUpdate) {
        try {

            Teacher teacher=teacherRepository.findById(id).orElseThrow();
            teacher.setName(teacherUpdate.getName());
            teacher.setSurname(teacherUpdate.getSurname());
            teacher.setEmail(teacherUpdate.getEmail());
            teacher.setActive(teacherUpdate.isActive());
            teacher.setSpecialty(teacherUpdate.getSpecialty());

            MultipartFile file = teacherUpdate.getImage();
            if (file != null && !file.isEmpty()) {
                teacher.setImage(saveImage(file));
            }

            teacherRepository.save(teacher);


            return true;
        }catch (Exception e){
            return false;

        }

    }

    @Override
    public List<TeacherDashboardDto> getDashboardTeachers() {
        List<Teacher> teacherList = teacherRepository.findAllByActiveTrue();
        if(teacherList.isEmpty()){
            return List.of();
        }
        List<TeacherDashboardDto> teacherDashboardDtoList =teacherList.stream()
                .map(teacher -> modelMapper.map(teacher, TeacherDashboardDto.class)).toList();
        return teacherDashboardDtoList;
    }

    @Override
    public TeacherUpdateDto getUpdatedTeacher(Long id) {
        Teacher teacher=teacherRepository.findById(id).orElseThrow();
        TeacherUpdateDto teacherUpdateDto=modelMapper.map(teacher,TeacherUpdateDto.class);
        return teacherUpdateDto;
    }

    @Override
    public Teacher getTeacherById(Long id) {
        return teacherRepository.findById(id).orElseThrow();
    }

    @Override
    public boolean deleteTeacher(Long id) {

        try {
            Teacher teacher=teacherRepository.findById(id).orElseThrow();
            teacher.setActive(false);
            teacherRepository.save(teacher);
            return true;
        }catch (Exception e){
            return false;
        }
    }
    private String saveImage(MultipartFile file) {
        try {
            String uploadDir = "uploads/teachers/";
            File folder = new File(uploadDir);
            if (!folder.exists()) {
                folder.mkdirs();
            }

            String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            File destination = new File(uploadDir + fileName).getAbsoluteFile();

            file.transferTo(destination);

            return "/uploads/teachers/" + fileName;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

}

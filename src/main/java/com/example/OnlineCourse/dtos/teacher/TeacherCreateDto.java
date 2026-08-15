package com.example.OnlineCourse.dtos.teacher;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TeacherCreateDto {
    private String name;
    private String surname;
    private String shortDescription;
    private MultipartFile image;
    private String specialty;
    private String email;
    private String password;
    private String phone;
    private boolean active;


}

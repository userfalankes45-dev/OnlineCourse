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
public class TeacherUpdateDto {
    private Long id;
    private String name;
    private String surname;
    private String shortDescription;
    private String email;
    private boolean active;
    private MultipartFile image;
    private String specialty;
}

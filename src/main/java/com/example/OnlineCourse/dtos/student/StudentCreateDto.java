package com.example.OnlineCourse.dtos.student;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class StudentCreateDto {
    private Long id;
    private Long courseId;
    private Date date;
    private String name;
    private String surname;
    private String email;
    private String password;
    private boolean active;
    private String courseName;
    private String phone;
}

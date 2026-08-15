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
public class StudentDashboardDto {
    private Long id;
    private Date date;
    private String courseName;
    private String phone;
    private String name;
    private String password;
    private String surname;
    private String email;
    private String category;
    private boolean active;
}

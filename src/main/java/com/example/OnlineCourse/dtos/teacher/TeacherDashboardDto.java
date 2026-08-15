package com.example.OnlineCourse.dtos.teacher;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TeacherDashboardDto {
    private Long id;
    private String name;
    private String image;
    private String surname;
    private String email;
    private String specialty;
    private String shortDescription;
    private String phone;
    private boolean active;


}

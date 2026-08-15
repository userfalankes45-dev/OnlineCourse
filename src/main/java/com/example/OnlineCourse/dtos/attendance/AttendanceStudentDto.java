package com.example.OnlineCourse.dtos.attendance;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class AttendanceStudentDto {
    private Long id;
    private String fullName;
    private String email;
}

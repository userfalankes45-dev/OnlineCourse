package com.example.OnlineCourse.dtos.course;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EnrolledCourseDto {
    private String name;
    private String teacherName;
    private Date enrolledDate;
    private String status;
    private String statusBadgeClass;
}

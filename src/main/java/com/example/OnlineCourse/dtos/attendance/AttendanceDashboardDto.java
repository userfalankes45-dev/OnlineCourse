package com.example.OnlineCourse.dtos.attendance;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AttendanceDashboardDto {

    private Long id;
    private String studentName;
    private String studentEmail;
    private String courseName;
    private Date date;
    private String lessonTopic;
    private boolean excused;
    private String note;
}
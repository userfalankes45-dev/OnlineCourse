package com.example.OnlineCourse.dtos.attendance;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class AttendanceCreateDto {

    private Long courseId;
    private Long studentId;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date date;

    private String lessonTopic;
    private boolean excused;
    private String note;
}
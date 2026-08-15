package com.example.OnlineCourse.dtos.videolesson;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VideoLessonDashboardDto {
    private Long id;
    private String title;
    private Long courseId;
    private String courseName;
    private String videoPath;
    private Integer orderIndex;
    private Date date;
    private Boolean vipOnly;
}
package com.example.OnlineCourse.dtos.videolesson;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VideoLessonPublicDto {
    private Long id;
    private String title;
    private String description;
    private String videoPath;
    private String courseName;
    private boolean vipOnly;
}

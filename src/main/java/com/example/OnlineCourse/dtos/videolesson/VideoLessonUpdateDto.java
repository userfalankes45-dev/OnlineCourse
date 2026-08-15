package com.example.OnlineCourse.dtos.videolesson;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class VideoLessonUpdateDto {
    private String title;
    private String description;
    private Long courseId;
    private Integer orderIndex;
    private MultipartFile video;
    private Boolean vipOnly;
}
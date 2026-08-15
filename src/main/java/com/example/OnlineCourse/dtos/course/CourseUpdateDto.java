package com.example.OnlineCourse.dtos.course;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CourseUpdateDto {
    private Long id;
    private String name;
    private String teacherName;
    private Long teacherAccountId;
    private String categoryName;
    private String shortDescription;
    private String information;
    private BigDecimal price;
    private BigDecimal discountPrice;
    private String password;
    private MultipartFile image;
    private String category;
    private Integer studentCount;
    private Double rating;
    private Boolean active;
    private LocalDateTime createdAt;
    private String introVideoUrl;
    private String level;
    private Integer lessonCount;
    private Integer topicCount;


}
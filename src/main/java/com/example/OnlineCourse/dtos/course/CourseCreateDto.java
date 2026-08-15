package com.example.OnlineCourse.dtos.course;


import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CourseCreateDto {
    private String name;
    private String teacherId;
    private String teacherName;
    @Column(name="price",precision=10,scale = 2)
    private BigDecimal price;
    @Column(name = "discount",precision = 10,scale = 2)
    private BigDecimal discountPrice;
    private String information;
    private String password;
    public String shortDescription;
    private MultipartFile image;
    private Integer lessonCount;
    private Integer topicCount;
    private Double rating;
    private String categoryName;
    private String introVideoUrl;
    private Boolean active;
    private int quantity;
    private int studentCount;
    private String level;
    private Long teacherAccountId;


}
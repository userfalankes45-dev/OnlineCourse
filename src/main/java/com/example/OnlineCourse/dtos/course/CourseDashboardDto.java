package com.example.OnlineCourse.dtos.course;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CourseDashboardDto {
    private Long id;
    private String name;
    private String password;
    private String teacherName;
    private String categoryName;
    private String image;
    private Date date;
    private BigDecimal price;
    private String category;
    private Integer studentCount;
    private Double rating;
    private Boolean active;
    private String level;

}

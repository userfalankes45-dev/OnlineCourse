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
public class CourseDto {
    private long id;
    private String name;
    private String password;
    private Date date;
    private String categoryName;
    private BigDecimal price;
    private BigDecimal discount;
    private String image;
    private int studentCount;
    private Double rating;
    private Boolean active;
    private String level;

}

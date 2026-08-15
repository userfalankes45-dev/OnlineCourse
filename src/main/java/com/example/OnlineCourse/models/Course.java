package com.example.OnlineCourse.models;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="price",precision=10,scale = 2)
    private BigDecimal price;
    @Column(name = "discount",precision = 10,scale = 2)
    private BigDecimal discountPrice;
    private String name;
    private String teacherName;
    private String password;
    private Date date;
    private String shortDescription;
    private String information;
    private String image;
    private Integer lessonCount;
    private Integer topicCount;
    private int quantity;
    private Double rating;
    private String slug;
    private String introVideoUrl;
    private Boolean active;
    private int studentCount=0;
    private String level;

    @ManyToOne
    private Category category;

    @ManyToOne
    private User teacher;





}
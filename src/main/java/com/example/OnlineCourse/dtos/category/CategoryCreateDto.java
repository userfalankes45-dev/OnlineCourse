package com.example.OnlineCourse.dtos.category;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CategoryCreateDto {
    private String name;
    private String slug;
    private String icon;
    private String shortDescription;
    private MultipartFile image;
    private String seoTitle;
    private String seoKeywords;
    private boolean active;
}

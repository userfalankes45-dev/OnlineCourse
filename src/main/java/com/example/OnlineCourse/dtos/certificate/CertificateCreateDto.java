package com.example.OnlineCourse.dtos.certificate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CertificateCreateDto {
    private Long studentId;
    private Long courseId;
    private String courseName;
    private String studentName;
    private LocalDate issueDate;
    private Integer score;
    private String certificateNumber;
    private String studentSurname;
}

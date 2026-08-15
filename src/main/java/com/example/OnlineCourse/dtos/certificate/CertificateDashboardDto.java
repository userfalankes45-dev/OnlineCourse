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
public class CertificateDashboardDto {
    private Long id;
    private String certificateNumber;
    private Long studentId;
    private Long courseId;
    private String courseName;
    private String studentName;
    private String studentSurname;
    private boolean active;
    private LocalDate issueDate;
    private Integer score;
    private String certificateUrl;
}

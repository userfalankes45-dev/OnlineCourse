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
public class CertificateUpdateDto {
    private Long id;
    private String certificateNumber;
    private String studentName;
    private String courseName;
    private LocalDate issueDate;
    private Integer score;
}

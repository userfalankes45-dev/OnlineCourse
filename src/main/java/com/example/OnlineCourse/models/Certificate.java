package com.example.OnlineCourse.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "certificates")
public class Certificate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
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


package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.models.Certificate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CertificateRepository extends JpaRepository<Certificate, Long> {
    long countByCourseId(Long courseId);
}

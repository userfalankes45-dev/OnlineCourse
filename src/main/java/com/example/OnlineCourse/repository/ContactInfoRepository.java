package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.models.ContactInfo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactInfoRepository extends JpaRepository<ContactInfo,Long> {
}

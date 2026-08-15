package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.models.Photo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhotoRepository extends JpaRepository<Photo, Long> {
}

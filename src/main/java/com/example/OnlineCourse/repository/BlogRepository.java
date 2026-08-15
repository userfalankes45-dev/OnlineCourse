package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.models.Blog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository extends JpaRepository<Blog, Long> {
}

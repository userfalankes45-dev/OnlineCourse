package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.models.VideoLesson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VideoLessonRepository extends JpaRepository<VideoLesson, Long> {
    List<VideoLesson> findByCourseIdOrderByOrderIndexAsc(Long courseId);
    List<VideoLesson> findAllByOrderByOrderIndexAsc();
    List<VideoLesson> findByVipOnlyFalseOrderByOrderIndexAsc();
}
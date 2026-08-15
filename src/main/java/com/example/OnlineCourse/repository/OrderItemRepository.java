package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.models.Course;
import com.example.OnlineCourse.models.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    void deleteByCourse(Course course);
}

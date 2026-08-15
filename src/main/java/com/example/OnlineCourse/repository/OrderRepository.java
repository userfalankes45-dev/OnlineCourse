package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.enums.OrderStatus;
import com.example.OnlineCourse.models.Course;
import com.example.OnlineCourse.models.Order;
import com.example.OnlineCourse.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserAndOrderStatusIn(User user, List<OrderStatus> statuses);
    List<Order> findByCourseAndOrderStatusIn(Course course, List<OrderStatus> statuses);
    void deleteByCourse(Course course);
}

package com.example.OnlineCourse.services.Impl;

import com.example.OnlineCourse.dtos.course.EnrolledCourseDto;
import com.example.OnlineCourse.enums.OrderStatus;
import com.example.OnlineCourse.models.Order;
import com.example.OnlineCourse.models.User;
import com.example.OnlineCourse.repository.OrderRepository;
import com.example.OnlineCourse.repository.UserRepository;
import com.example.OnlineCourse.services.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor

public class OrderServiceImpl implements OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    @Override
    public List<EnrolledCourseDto> getEnrolledCourses(String email) {
        User user = userRepository.findByEmail(email);
        List<Order> orders = orderRepository.findByUserAndOrderStatusIn(
                user, List.of(OrderStatus.ENROLLED, OrderStatus.ACTIVE, OrderStatus.COMPLETED));

        return orders.stream().map(order -> {
            EnrolledCourseDto dto = new EnrolledCourseDto();
            dto.setName(order.getCourse().getName());
            dto.setTeacherName(order.getCourse().getTeacherName());
            dto.setEnrolledDate(order.getOrderDate());
            dto.setStatus(mapStatusLabel(order.getOrderStatus()));
            dto.setStatusBadgeClass(mapStatusBadgeClass(order.getOrderStatus()));
            return dto;
        }).toList();
    }

    private String mapStatusLabel(OrderStatus status) {
        return switch (status) {
            case COMPLETED -> "Tamamlanıb";
            case ENROLLED, ACTIVE -> "Aktiv";
            default -> status.name();
        };
    }

    private String mapStatusBadgeClass(OrderStatus status) {
        return switch (status) {
            case COMPLETED -> "bg-primary";
            case ENROLLED, ACTIVE -> "bg-success";
            default -> "bg-secondary";
        };
    }
    }

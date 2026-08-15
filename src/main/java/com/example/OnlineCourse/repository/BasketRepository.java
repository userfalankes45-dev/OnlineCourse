package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.models.Basket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BasketRepository extends JpaRepository<Basket, Long> {
    Basket findByProductIdAndUserId(long productId, Long id);

    List<Basket> findByUserId(Long id);
}

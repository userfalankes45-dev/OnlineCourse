package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.models.Basket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BannerRepository extends JpaRepository<Basket,Long> {
}

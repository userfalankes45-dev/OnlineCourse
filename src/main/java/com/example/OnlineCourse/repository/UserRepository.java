package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String username);
    User findByConfirmationCode(String token);
    List<User> findByRoles_Name(String roleName);
}

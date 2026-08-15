package com.example.OnlineCourse.repository;

import com.example.OnlineCourse.models.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);
}

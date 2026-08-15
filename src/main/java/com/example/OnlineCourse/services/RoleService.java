package com.example.OnlineCourse.services;

import com.example.OnlineCourse.models.Role;

public interface RoleService {
    Role findByName(String name);
}

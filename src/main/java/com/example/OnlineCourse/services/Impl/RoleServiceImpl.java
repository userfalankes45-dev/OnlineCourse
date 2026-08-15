package com.example.OnlineCourse.services.Impl;

import com.example.OnlineCourse.models.Role;
import com.example.OnlineCourse.repository.RoleRepository;
import com.example.OnlineCourse.services.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    @Override
    public Role findByName(String name) {
        return roleRepository.findByName(name);
    }
}

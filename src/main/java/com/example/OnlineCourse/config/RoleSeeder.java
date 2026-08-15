package com.example.OnlineCourse.config;

import com.example.OnlineCourse.models.Role;
import com.example.OnlineCourse.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor

public class RoleSeeder implements CommandLineRunner {
    private final RoleRepository roleRepository;

    @Override
    public void run(String... args)  {
        createRoleIfNotExists("ROLE_ADMIN");
        createRoleIfNotExists("ROLE_TEACHER");
        createRoleIfNotExists("ROLE_USER");

    }
    private void createRoleIfNotExists(String name) {
        if (roleRepository.findByName(name) == null) {
            Role role = new Role();
            role.setName(name);
            roleRepository.save(role);
        }
    }
}

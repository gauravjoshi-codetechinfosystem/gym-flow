package com.gymflow.GymFlow.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.gymflow.GymFlow.repository.RoleRepository;

import com.gymflow.GymFlow.entity.Role;
import com.gymflow.GymFlow.enums.RoleName;

@Configuration
public class RoleSeeder {

	@Bean
	CommandLineRunner seedRoles(RoleRepository repository) {
        return args -> {
            for (RoleName roleName : RoleName.values()) {
                if (repository.findByName(roleName).isEmpty()) {
                    repository.save(new Role(roleName));
                }
            }
        };
    }
}

package com.gymflow.GymFlow.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import com.gymflow.GymFlow.entity.*;
import com.gymflow.GymFlow.enums.RoleName;
import com.gymflow.GymFlow.repository.RoleRepository;

@Configuration
public class RoleInitializer implements CommandLineRunner{

	private RoleRepository roleRepository;
	
	public RoleInitializer(RoleRepository roleRepository) {
		this.roleRepository=roleRepository;
	}
	
	public void run(String... args) throws Exception {
        for (RoleName roleName : RoleName.values()) {
            if (roleRepository.findByName(roleName).isEmpty()) {
                Role role = new Role();
                role.setName(roleName);
                roleRepository.save(role);
            }
        }
        System.out.println("Default roles initialized successfully");
    }
	
}

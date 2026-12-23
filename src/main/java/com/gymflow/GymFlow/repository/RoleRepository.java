package com.gymflow.GymFlow.repository;
import java.util.Optional;


import org.springframework.data.jpa.repository.JpaRepository;

import com.gymflow.GymFlow.entity.*;
import com.gymflow.GymFlow.enums.RoleName;


public interface RoleRepository extends JpaRepository<Role, Long>{
	Optional<Role> findByName(RoleName name);

}

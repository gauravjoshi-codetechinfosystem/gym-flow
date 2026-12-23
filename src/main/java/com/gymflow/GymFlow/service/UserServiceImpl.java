package com.gymflow.GymFlow.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.gymflow.GymFlow.dto.UserRequest;
import com.gymflow.GymFlow.dto.UserResponse;
import com.gymflow.GymFlow.entity.User;
import com.gymflow.GymFlow.entity.Role;
import com.gymflow.GymFlow.enums.RoleName;
import com.gymflow.GymFlow.exception.UserNotFoundException;
import com.gymflow.GymFlow.repository.RoleRepository;
import com.gymflow.GymFlow.repository.UserRepository;
import java.util.List;
import jakarta.transaction.Transactional;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	private final PasswordEncoder passwordEncoder;

	public UserServiceImpl(UserRepository userRepository, RoleRepository roleRepository,
			PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.roleRepository = roleRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Transactional
	public UserResponse registerUser(UserRequest request) {
		if (userRepository.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email already exist");
		}
		RoleName roleName = RoleName.MEMBER;

		Role role = roleRepository.findByName(roleName).orElseThrow(() -> new RuntimeException("Role not found"));

		User user = new User();
		user.setName(request.getName());
		user.setEmail(request.getEmail());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setPhone(request.getPhone());
		user.setEnabled(true);
		user.setRole(role);

		User savedUser = userRepository.save(user);

		return new UserResponse(savedUser.getId(), savedUser.getName(), savedUser.getEmail(), savedUser.getPhone(),
				savedUser.isEnabled(), savedUser.getRole().getName().name());
	}
	
	public UserResponse getUserById(Long id) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new UserNotFoundException("User not found with id :" + id));
		
		return new UserResponse(	
				user.getId(),
				user.getName(), 
				user.getEmail(), 
				user.getPhone(),
				user.isEnabled(), 
				user.getRole().getName().name());
	}
	
	public List<UserResponse> getAllUsers() {	
		List<User> users = userRepository.findAll();
		
		return users.stream().map(user-> new UserResponse(
				user.getId(),
				user.getName(),
				user.getEmail(),
				user.getPhone(),
				user.isEnabled(),
				user.getRole().getName().name()
				)).toList();
	}	
	
	public UserResponse updateUser(Long id , UserRequest request) {
		User user = userRepository.findById(id).orElseThrow(()-> new UserNotFoundException("User not found with id :"+ id));
		user.setName(request.getName());
		user.setEmail(request.getEmail());
		user.setPhone(request.getPhone());

		User updatedUser = userRepository.save(user);
		return new UserResponse(
				updatedUser.getId(),
	            updatedUser.getName(),
	            updatedUser.getEmail(),
	            updatedUser.getPhone(),
	            updatedUser.isEnabled(),
	            updatedUser.getRole().getName().name());
	}
	public void deleteUser(Long id) {
		User user = userRepository.findById(id).orElseThrow(()-> new UserNotFoundException("User not found with id :"+ id));
		userRepository.delete(user);
	}

}

package com.gymflow.GymFlow.service;
import java.util.List;
import com.gymflow.GymFlow.dto.UserRequest;
import com.gymflow.GymFlow.dto.UserResponse;

public interface UserService {
	
	UserResponse registerUser(UserRequest request);
	UserResponse getUserById(Long id);
	List<UserResponse> getAllUsers();
	UserResponse updateUser(Long id , UserRequest request);
	
	void deleteUser(Long id);
	
	
	
}

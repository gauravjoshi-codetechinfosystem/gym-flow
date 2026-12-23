package com.gymflow.GymFlow.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequest {
	
	@NotBlank(message = "name is required")
	private String name ;
	
	@NotBlank(message = "email is required")
	@Email(message = "enter valid email address")
	private String email;
	
	@NotBlank(message = "password is required")
	@Size(min = 8, message = "password must contain at least 8 characters")
	private String password;

	private String phone;
}

package com.gymflow.GymFlow.dto;



import lombok.AllArgsConstructor;
import lombok.Getter;


@Getter
@AllArgsConstructor
public class UserResponse {

	  	private Long id;
	    private String name;
	    private String email;
	    private String phone;
	    private boolean enabled;
	    private String role;
}

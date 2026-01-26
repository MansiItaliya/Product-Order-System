package com.example.Request;

import jakarta.validation.constraints.NotBlank;

public class AuthRequest {
	
	@NotBlank(message ="email must not be empty")
	private String email;
	
	@NotBlank(message ="password must not be empty")
	private String password;
	
	public AuthRequest() {}
	
	public AuthRequest(String email, String password) {
		super();
		this.email = email;
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}	
}

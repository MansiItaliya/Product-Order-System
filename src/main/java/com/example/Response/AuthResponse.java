package com.example.Response;

import com.example.Model.Users;

public class AuthResponse {
	
	private Integer id;
	private String email;
	private String token;
	
	public AuthResponse() {}	
	
	public AuthResponse(Integer id, String email) {
		super();
		this.id = id;
		this.email = email;
	}

	public AuthResponse(Integer id, String email, String token) {
		super();
		this.id = id;
		this.email = email;
		this.token = token;
	}
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public static AuthResponse getResponse(Users usersExist) {
		return new AuthResponse(usersExist.getId(), usersExist.getEmail());
	}	

}

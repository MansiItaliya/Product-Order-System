package com.example.GlobalException;

public class UserAuthenticationException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;
	
	public String error;
	
	public UserAuthenticationException() {}
	
	public UserAuthenticationException(String error) {
		super();
		this.error = error;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

}

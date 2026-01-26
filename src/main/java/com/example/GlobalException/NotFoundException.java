package com.example.GlobalException;

public class NotFoundException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;
	
	public String error;
	
	public NotFoundException() {}
	
	public NotFoundException(String error) {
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

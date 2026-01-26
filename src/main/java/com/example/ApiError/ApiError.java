package com.example.ApiError;

import java.time.LocalDateTime;
import java.util.List;

public class ApiError {

	private Integer status;
	private String error;
	private String messages;
	private String path;
	private LocalDateTime timeStamps;
	
	private List<SubError> subErrors;
	
	public ApiError() {}	

	public ApiError(Integer status, String messages, String error, String path) {
		super();
		this.status = status;
		this.messages = messages;
		this.error = error;		
		this.path = path;
		this.timeStamps = LocalDateTime.now();
	}

	public ApiError(Integer status, String error, String messages, String path,List<SubError> subErrors) {
		super();
		this.status = status;
		this.error = error;
		this.messages = messages;
		this.path = path;
		this.timeStamps = LocalDateTime.now();
		this.subErrors = subErrors;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	public LocalDateTime getTimeStamps() {
		return timeStamps;
	}

	public String getMessages() {
		return messages;
	}

	public void setMessages(String messages) {
		this.messages = messages;
	}

	public List<SubError> getSubErrors() {
		return subErrors;
	}

	public void setSubErrors(List<SubError> subErrors) {
		this.subErrors = subErrors;
	}

	public void setTimeStamps(LocalDateTime timeStamps) {
		this.timeStamps = timeStamps;
	}	
}

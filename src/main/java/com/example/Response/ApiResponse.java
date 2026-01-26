package com.example.Response;

import java.time.LocalDateTime;
import java.util.List;

public class ApiResponse {
	
	private Object data;
	private List<Object> dataArray;
	private LocalDateTime dateTime=LocalDateTime.now();
	
	public ApiResponse() {}
	public ApiResponse(Object data) {
		this.data = data;
	}
	
	public ApiResponse(List<Object> dataArray) {
		super();
		this.dataArray = dataArray;
	}
	
	public ApiResponse(Object data, List<Object> dataArray) {
		super();
		this.data = data;
		this.dataArray = dataArray;
	}
	public Object getData() {
		return data;
	}
	public void setData(Object data) {
		this.data = data;
	}
	public List<Object> getDataArray() {
		return dataArray;
	}
	public void setDataArray(List<Object> dataArray) {
		this.dataArray = dataArray;
	}
	public LocalDateTime getDateTime() {
		return dateTime;
	}
	public void setDateTime(LocalDateTime dateTime) {
		this.dateTime = dateTime;
	}

}

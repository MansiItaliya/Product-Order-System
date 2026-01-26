package com.example.Response;

import java.time.LocalDateTime;

//interface
public interface UsersOrderDetails {
	
	public Integer getId();
	public Integer getUsersId();
	public Integer getProductId();
	public String getEmail();
	public Long getPrice();
	public Integer getQuantity();
	public Long getTotal();
	public LocalDateTime getOrderDate();

}

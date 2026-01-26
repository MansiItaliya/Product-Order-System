package com.example.Request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class OrderRequest {
	
	@NotBlank(message = "Product name must not be empty")
	private String pname;
	
	@NotNull(message = "Product quantity must not be empty")
	private Integer quantity;
	
	public OrderRequest() {}
	
	public OrderRequest(String pname, Integer quantity) {
		this.pname = pname;
		this.quantity = quantity;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	
	
}

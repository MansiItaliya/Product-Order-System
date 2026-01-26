package com.example.Model;

import java.util.Date;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

@MappedSuperclass
public class Auditable {
	 
	@Schema(hidden = true)
	@Column(name="createddate")
	private Long createdDate;
	
	@Schema(hidden = true)
	@Column(name="modifieddate")
	private Long modifiedDate;
	
	@PrePersist
	public void onCreate() {
		this.createdDate=new Date().getTime();
		this.onUpdate();
	}
	
	@PreUpdate
	public void onUpdate() {
		this.modifiedDate=new Date().getTime();
	}

	public Auditable() {}

	public Auditable(Long createdDate, Long modifiedDate) {
		super();
		this.createdDate = createdDate;
		this.modifiedDate = modifiedDate;
	}

}

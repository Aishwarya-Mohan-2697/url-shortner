package com.example.demo.dto;

import java.time.LocalDateTime;

public class UserResponseDTO {
	private Long userid;
	private String email;
	private LocalDateTime createdat;
	
	public UserResponseDTO() {
		
	}
	
	public UserResponseDTO(Long userid, String email, LocalDateTime createdat) {
		this.userid = userid;
		this.email = email;
		this.createdat = createdat;
	}
	
	public Long getUserid() {
		return userid;
	}
	
	public String getEmail() {
		return email;
	}
	
	public LocalDateTime getCreatedat() {
		return createdat;
	}
	
}

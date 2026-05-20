package com.example.demo.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class UrlRequestDTO {
	@NotBlank(message = "Original URL must not be blank")
	private String originalurl;
	
	@NotNull(message = "User id must not be blank")
	private Long userid;
		
	public UrlRequestDTO() {
		
	}
	
	public UrlRequestDTO(String originalurl, Long userid) {
		this.originalurl = originalurl;
		this.userid = userid;
	}
	
	public String getOriginalurl() {
		return originalurl;
	}
	
	public void setOriginalurl(String originalurl) {
		this.originalurl = originalurl;
	}
	
	public Long getUserid() {
		return userid;
	}
	
	public void setUserid(Long userid) {
		this.userid = userid;
	}

}

package com.example.demo.dto;

import java.time.LocalDateTime;

public class UrlResponseDTO {
	private Long urlid;
	private String originalurl;
	private String shortcode;
	private LocalDateTime createdat;
	private LocalDateTime expiresat;
	private String shorturl;
	private boolean isactive;
	
	public UrlResponseDTO() {
		
	}
	
	public UrlResponseDTO(Long urlid, String originalurl, String shorturl, LocalDateTime createdat, LocalDateTime expiresat, boolean isactive) {
		this.urlid = urlid;
		this.originalurl = originalurl;
		this.shorturl = shorturl;
		this.createdat = createdat;
		this.expiresat = expiresat;
		this.isactive = isactive;
	}
	
	public Long getUrlId() {
		return this.urlid;
	}
	
	public String getOriginalUrl() {
		return this.originalurl;
	}
	
	public String getShortCode() {
		return this.shortcode;
	}
	
	public LocalDateTime getCreatedAt() {
		return this.createdat;
	}
	
	public LocalDateTime getExpiresAt() {
		return this.expiresat;
	}
	
	public String getShortUrl() {
		return this.shorturl;
	}
	
	public boolean getIsActive() {
		return this.isactive;
	}

}

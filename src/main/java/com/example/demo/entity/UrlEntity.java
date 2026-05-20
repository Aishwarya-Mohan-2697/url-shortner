package com.example.demo.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "urls")
public class UrlEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long urlid;
	
	@NotBlank(message = "Original URL must not be blank")
	@Column(nullable = false)
	private String originalurl;
	
	private String shortcode;
	
	@CreationTimestamp
	private LocalDateTime createdat;
	
	private LocalDateTime expiresat;
	
	@Column(name = "userid")
	private Long userid;
	
	private boolean isactive;
	
	public UrlEntity() {
		
	}
	
	public UrlEntity(Long urlid, String originalurl, String shortcode, LocalDateTime createdat, LocalDateTime expiresat,
			Long userid, boolean isactive) {
		this.urlid = urlid;
		this.originalurl = originalurl;
		this.shortcode = shortcode;
		this.createdat = createdat;
		this.expiresat = expiresat;
		this.userid = userid;
		this.isactive = isactive;
	}
	
	public UrlEntity(String originalurl, String shortcode, LocalDateTime createdat, LocalDateTime expiresat,
			Long userid, boolean isactive) {
		this.originalurl = originalurl;
		this.shortcode = shortcode;
		this.createdat = createdat;
		this.expiresat = expiresat;
		this.userid = userid;
		this.isactive = isactive;
	}
	
	public Long getUrlid() {
		return urlid;
	}
	
	public String getOriginalurl() {
		return originalurl;
	}
	
	public void setOriginalurl(String originalurl) {
		this.originalurl = originalurl;
	}
	
	public String getShortcode() {
		return shortcode;
	}
	
	public void setShortcode(String shortcode) {
		this.shortcode = shortcode;
	}
	
	public LocalDateTime getCreatedat() {
		return createdat;
	}
	
	public void setCreatedat(LocalDateTime createdat) {
		this.createdat = createdat;
	}
	
	public LocalDateTime getExpiresat() {
		return expiresat;
	}
	
	public void setExpiresat(LocalDateTime expiresat) {
		this.expiresat = expiresat;
	}
	
	public Long getUserid() {
		return userid;
	}
	
	public void setUserid(Long userid) {
		this.userid = userid;
	}
	
	public boolean getIsactive() {
		return isactive;
	}
	
	public void setIsactive(boolean isactive) {
		this.isactive = isactive;
	}

}

package com.example.demo.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "urluser")
public class UserEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long userid;
	
//	@NotBlank(message = "Email must not be blank")
	@Email(message = "Email should be valid")
	private String email;
	
//	@NotBlank(message = "Password must not be blank")
	private String passwordhash;
	
	@CreationTimestamp
	private LocalDateTime createdat;
	
	public UserEntity() {
		
	}
	
	public UserEntity(Long userid, String email, String passwordhash, LocalDateTime createdat) {
		this.userid = userid;
		this.email = email;
		this.passwordhash = passwordhash;
		this.createdat = createdat;
	}
	
	public UserEntity(String email, String passwordhash, LocalDateTime createdat) {
		this.email = email;
		this.passwordhash = passwordhash;
		this.createdat = createdat;
	}
	
	public Long getUserid() {
		return userid;
	}
	
	public String getEmail() {
		return email;
	}
	
	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getPasswordhash() {
		return passwordhash;
	}
	
	public void setPasswordhash(String passwordhash) {
		this.passwordhash = passwordhash;
	}
	
	public LocalDateTime getCreatedat() {
		return createdat;
	}
	
	public void setCreatedat(LocalDateTime createdat) {
		this.createdat = createdat;
	}

}

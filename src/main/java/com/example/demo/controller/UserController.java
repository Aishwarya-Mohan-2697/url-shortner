package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.UserRequestDTO;
import com.example.demo.dto.UserResponseDTO;
import com.example.demo.entity.UserEntity;
import com.example.demo.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/urlapi/v1/user")
public class UserController {
	@Autowired
	private UserService userservice;
	
	@GetMapping("/{userid}")
	public UserResponseDTO fetchUserById(@PathVariable Long userid) {
		UserResponseDTO user = userservice.fetchUser(userid);
		return user;
	}
	
	@GetMapping
	public List<UserEntity> fetchUsersList() {
		List<UserEntity> users = userservice.fetchAllUsers();
		return users;
	}
	
	@PostMapping
	public ResponseEntity<UserResponseDTO> createNewUser(@Valid @RequestBody UserRequestDTO user) {
		UserResponseDTO newUser = userservice.createUser(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
	}

	@PutMapping("/{userid}")
	public ResponseEntity<UserResponseDTO> updateExistingUser(@Valid @RequestBody UserRequestDTO userToBeUpdated, @PathVariable Long userid) {
		UserResponseDTO updatedUser = userservice.updateUser(userid, userToBeUpdated);
		return ResponseEntity.ok(updatedUser);
	}
	
	@DeleteMapping("/{userid}")
	public ResponseEntity<String> deleteUser(@PathVariable Long userid) {
		userservice.deleteUser(userid);
		return ResponseEntity.ok("User deleted of id: "+userid);
	}
	
	
}

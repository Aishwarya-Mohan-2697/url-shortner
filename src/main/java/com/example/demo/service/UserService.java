package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.demo.dto.UserRequestDTO;
import com.example.demo.dto.UserResponseDTO;
import com.example.demo.entity.UserEntity;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.UserRepository;


@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	public UserResponseDTO fetchUser(Long userid) {
        UserEntity user = userRepository.findById(userid)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + userid));
        return mappedResponseDTO(user);
    }
	
	public List<UserEntity> fetchAllUsers() {
		List<UserEntity> users = userRepository.findAll();
		return users;
	}
	
	public UserResponseDTO createUser(UserRequestDTO userRequestDTO) {
		UserEntity user = new UserEntity();
		user.setEmail(userRequestDTO.getEmail());
		user.setPasswordhash(passwordEncoder.encode(userRequestDTO.getPassword()));
		UserEntity newUser = userRepository.save(user);
		return mappedResponseDTO(newUser);
	}
	
	public UserResponseDTO updateUser(Long userid, UserRequestDTO userRequestDTO) {
		UserEntity user = userRepository.findById(userid).orElseThrow(
				() -> new ResourceNotFoundException("User not found with id: " + userid));
		
		user.setEmail(userRequestDTO.getEmail());
		user.setPasswordhash(passwordEncoder.encode(userRequestDTO.getPassword()));
		
		UserEntity updatedUser = userRepository.save(user);
		return mappedResponseDTO(updatedUser);
	}
	
	public void deleteUser(Long userid) {
		UserEntity user = userRepository.findById(userid).orElseThrow(
				() -> new ResourceNotFoundException("User not found with id: " + userid));
		userRepository.delete(user);
	}
	
	private UserResponseDTO mappedResponseDTO(UserEntity user) {
		return new UserResponseDTO (
				user.getUserid(),
				user.getEmail(),
				user.getCreatedat()
		);
	}

}

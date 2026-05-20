package com.example.demo.service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.UrlRequestDTO;
import com.example.demo.dto.UrlResponseDTO;
import com.example.demo.entity.UrlEntity;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.UrlRepository;
import com.example.demo.repository.UserRepository;

@Service
public class UrlService {
	private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int SHORT_CODE_LENGTH = 6;
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final String BASE_URL = "http://localhost:8080/";
    
	@Autowired
	private UrlRepository urlRepository;
	
	@Autowired
	private UserRepository userRepository;
	
	public UrlResponseDTO fetchUrlByShortCode(String shortcode) {
		UrlEntity url = urlRepository.findByShortcode(shortcode)
					 .orElseThrow(() -> new ResourceNotFoundException("Url based on the short code is not found: "+ shortcode));
		return mappedResponseDTO(url);
	}
	
	public UrlResponseDTO createShortUrl(UrlRequestDTO urlRequestDTO) {
		userRepository.findById(urlRequestDTO.getUserid())
        .orElseThrow(() -> new ResourceNotFoundException(
                "User not found with id: " + urlRequestDTO.getUserid()));
		UrlEntity url = new UrlEntity();
		String shortUrl = generateShortUrl();
		url.setUserid(urlRequestDTO.getUserid());
		url.setOriginalurl(urlRequestDTO.getOriginalurl());
		url.setShortcode(shortUrl);
		url.setExpiresat(LocalDateTime.now().plusMinutes(30));
		url.setIsactive(true);
		UrlEntity newUrl = urlRepository.save(url);
		return mappedResponseDTO(newUrl);
	}
	
	public UrlResponseDTO updateUrl(UrlRequestDTO urlRequestDTO, Long urlid) {
		userRepository.findById(urlRequestDTO.getUserid())
        .orElseThrow(() -> new ResourceNotFoundException(
                "User not found with id: " + urlRequestDTO.getUserid()));
		
		UrlEntity url = urlRepository.findById(urlid).orElseThrow(() -> new ResourceNotFoundException("Url not found with the id: "+ urlid));
		
		url.setOriginalurl(urlRequestDTO.getOriginalurl());
		urlRepository.save(url);
		return mappedResponseDTO(url);
	}
	
	public void deleteUrl(Long urlid) {		
		urlRepository.findById(urlid).orElseThrow(() -> new ResourceNotFoundException("Url not found with the id: "+ urlid));
		urlRepository.deleteById(urlid);
	}
	
	private String generateShortUrl() {
		String code;
		do {
			StringBuilder sb = new StringBuilder(SHORT_CODE_LENGTH);
			for(int i=0; i<SHORT_CODE_LENGTH; i++) {
				sb.append(CHARACTERS.charAt(RANDOM.nextInt(CHARACTERS.length())));
			}
			code = sb.toString();
		}
		while(urlRepository.existsByShortcode(code));
		return code;
	}
	
	private UrlResponseDTO mappedResponseDTO(UrlEntity url) {
		return new UrlResponseDTO (
				url.getUrlid(),
				url.getOriginalurl(),
				BASE_URL + url.getShortcode(),
				url.getCreatedat(),
				url.getExpiresat(),
				url.getIsactive()
				);
	}

}

package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.UrlRequestDTO;
import com.example.demo.dto.UrlResponseDTO;
import com.example.demo.service.UrlService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/urlapi/v1/url")
public class UrlController {
	@Autowired
	private UrlService urlService;
	
	@GetMapping("/{shortcode}")
	public ResponseEntity<UrlResponseDTO> retriveUrlDetails(@Valid @PathVariable String shortcode) {
		UrlResponseDTO url = urlService.fetchUrlByShortCode(shortcode);
		return ResponseEntity.ok(url);
	}
	
	@PostMapping
	public ResponseEntity<UrlResponseDTO> createNewShortUrl(@Valid @RequestBody UrlRequestDTO url) {
		UrlResponseDTO shortUrl = urlService.createShortUrl(url);
		return ResponseEntity.status(HttpStatus.CREATED).body(shortUrl);
	}
	
	@PutMapping("/{urlid}")
	public ResponseEntity<UrlResponseDTO> updateOriginalUrl(@Valid @RequestBody UrlRequestDTO url, @PathVariable Long urlid) {
		UrlResponseDTO updatedUrl = urlService.updateUrl(url, urlid);
		return ResponseEntity.ok(updatedUrl);
	}
	
	@DeleteMapping("/{urlid}")
	public ResponseEntity<String> deleteOriginalUrl(@PathVariable Long urlid) {
		urlService.deleteUrl(urlid);
		return ResponseEntity.ok("User deleted of id: "+urlid);
	}

}

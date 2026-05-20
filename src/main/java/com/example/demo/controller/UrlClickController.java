package com.example.demo.controller;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.UrlClickService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("api/v1/urlclick")
public class UrlClickController {
	@Autowired
	private UrlClickService urlClickService;
	
	@GetMapping("/{shortcode}")
	public ResponseEntity<Void> fetchOriginalUrl(@PathVariable String shortcode, HttpServletRequest request, @RequestHeader(value = "Referer", required = false) String referrer) {
		String ipaddress = getClientIp(request);
		String useragent = request.getHeader("User-Agent");
		
		
		String originalUrl = urlClickService.recordAndReturnOriginalUrl(shortcode, ipaddress, referrer, useragent);
		
		if(!originalUrl.startsWith("http://") && !originalUrl.startsWith("https://"))
			originalUrl = "http://" + originalUrl;
		
		return ResponseEntity.status(302).location(URI.create(originalUrl)).build();
	}
	
	private String getClientIp(HttpServletRequest request) {
		String ipaddress = request.getHeader("X-Forwarded-For");
		if(ipaddress!=null && !ipaddress.isBlank())
			return ipaddress.split(",")[0].trim();
		
		String remoteAddr = request.getRemoteAddr();
	    return remoteAddr != null ? remoteAddr : "unknown";
	}
	
}

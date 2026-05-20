package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.UrlClickEvent;
import com.example.demo.entity.UrlEntity;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.ClickEventRepository;
import com.example.demo.repository.UrlRepository;

@Service
public class UrlClickService {
	@Autowired
	private UrlRepository urlRepository;
	
	@Autowired
	private ClickEventRepository clickEventRepository;
	
	public String recordAndReturnOriginalUrl(String shortcode, String ipaddress, String referrer, String useragent) {
		UrlEntity url = urlRepository.findByShortcode(shortcode)
				.orElseThrow(() -> new ResourceNotFoundException("Url not found with the shortcode : "+ shortcode));
		
		UrlClickEvent clickEvent = new UrlClickEvent();
		clickEvent.setUrl(url);
		clickEvent.setIpaddress(ipaddress != null ? ipaddress : "unknown");   // ← add here
		clickEvent.setUseragent(useragent != null ? useragent : "unknown");   // ← add here
		clickEvent.setReferrer(referrer != null ? referrer : "unknown"); 
		
		clickEventRepository.save(clickEvent);
		return url.getOriginalurl();
	}

}

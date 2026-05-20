package com.example.demo.dto;

import java.time.LocalDateTime;

public class ClickEventResponseDTO {
	private Long clickid;
	private Long urlid;
	private String shortcode;
	private LocalDateTime clickedat;
	private String ipaddress;
	private String useragent;
	private String referrer;
	
	public ClickEventResponseDTO() {
		
	}
	
	public ClickEventResponseDTO(Long clickid, Long urlid, String shortcode, LocalDateTime clickedat, String ipaddress, String useragent, String referrer) {
		this.clickid = clickid;
		this.urlid = urlid;
		this.shortcode = shortcode;
		this.clickedat = clickedat;
		this.ipaddress = ipaddress;
		this.useragent = useragent;
		this.referrer = referrer;
	}
	
	public Long getClickId() {
		return this.clickid;
	}
	
	public Long getUrlId() {
		return this.urlid;
	}
	
	public String getShortCode() {
		return this.shortcode;
	}
	
	public LocalDateTime getClickedAt() {
		return this.clickedat;
	}
	
	public String getIpAddress() {
		return this.ipaddress;
	}
	
	public String getUserAgent() {
		return this.useragent;
	}
	
	public String getReferrrer() {
		return this.referrer;
	}
	
}

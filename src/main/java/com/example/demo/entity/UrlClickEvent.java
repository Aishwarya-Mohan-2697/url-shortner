package com.example.demo.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "urlclickevent")
public class UrlClickEvent {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long clickid;
	
//	@Column(name = "urlid")
//	private Long urlid;
	
	@CreationTimestamp
	private LocalDateTime clickedat;
	
	private String ipaddress;
	private String useragent;
	private String referrer;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "urlid", nullable = false)
	private UrlEntity url;
	
	public UrlClickEvent() {
		
	}
	
//	public UrlClickEvent(Long clickid, Long urlid, LocalDateTime clickedat, String ipaddress, String useragent,
//			String referrer) {
//		this.clickid = clickid;
//		this.urlid = urlid;
//		this.clickedat = clickedat;
//		this.ipaddress = ipaddress;
//		this.useragent = useragent;
//		this.referrer = referrer;
//	}
//	
//	public UrlClickEvent(Long urlid, LocalDateTime clickedat, String ipaddress, String useragent, String referrer) {
//		this.urlid = urlid;
//		this.clickedat = clickedat;
//		this.ipaddress = ipaddress;
//		this.useragent = useragent;
//		this.referrer = referrer;
//	}
	
	public Long getClickid() {
		return clickid;
	}
	
//	public Long getUrlid() {
//		return urlid;
//	}
//	
//	public void setUrlid(Long urlid) {
//		this.urlid = urlid;
//	}
//	
	public LocalDateTime getClickedat() {
		return clickedat;
	}
	
	public void setClickedat(LocalDateTime clickedat) {
		this.clickedat = clickedat;
	}
	
	public String getIpaddress() {
		return ipaddress;
	}
	
	public void setIpaddress(String ipaddress) {
		this.ipaddress = ipaddress;
	}
	
	public String getUseragent() {
		return useragent;
	}
	
	public void setUseragent(String useragent) {
		this.useragent = useragent;
	}
	
	public String getReferrer() {
		return referrer;
	}
	
	public void setReferrer(String referrer) {
		this.referrer = referrer;
	}
	
	public UrlEntity getUrl() {
		return this.url;
	}
	
	public void setUrl(UrlEntity url) {
		this.url = url;
	}
}

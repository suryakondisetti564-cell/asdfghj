package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class latestrelease {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String templateurl;
	private String templatealt;
	private String bannerurl;
	private String banneralt;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTemplateurl() {
		return templateurl;
	}

	public void setTemplateurl(String templateurl) {
		this.templateurl = templateurl;
	}

	public String getTemplatealt() {
		return templatealt;
	}

	public void setTemplatealt(String templatealt) {
		this.templatealt = templatealt;
	}

	public String getBannerurl() {
		return bannerurl;
	}

	public void setBannerurl(String bannerurl) {
		this.bannerurl = bannerurl;
	}

	public String getBanneralt() {
		return banneralt;
	}

	public void setBanneralt(String banneralt) {
		this.banneralt = banneralt;
	}

	public latestrelease() {
		super();
		// TODO Auto-generated constructor stub
	}

	public latestrelease(Integer id, String templateurl, String templatealt, String bannerurl, String banneralt) {
		super();
		this.id = id;
		this.templateurl = templateurl;
		this.templatealt = templatealt;
		this.bannerurl = bannerurl;
		this.banneralt = banneralt;
	}

}

package com.ecommerce.EcommerceProject.Dto;

public class HomeScrollDto {
	
	private long id;
	private String url;
	private String name;
	
	public HomeScrollDto() {}
	
	public HomeScrollDto(long id,String url,String name) {
		this.id=id;
		this.name=name;
		this.url=url;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
}

package com.ecommerce.EcommerceProject.Dto;

public class ProductContainers {
	
	private long id;
	private String url;
	private String name;
	private int price;
	private String features;
	private String description;
	private boolean isAvailable;
	
	public ProductContainers() {}
	public ProductContainers(long id,String url,String name, int price, String features,String description,boolean isAvailable) {
		this.id=id;
		this.url=url;
		this.name=name;
		this.price=price;
		this.features=features;
		this.description=description;
		this.isAvailable=isAvailable;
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
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getFeatures() {
		return features;
	}
	public void setFeatures(String features) {
		this.features = features;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public boolean isAvailable() {
		return isAvailable;
	}
	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	
}

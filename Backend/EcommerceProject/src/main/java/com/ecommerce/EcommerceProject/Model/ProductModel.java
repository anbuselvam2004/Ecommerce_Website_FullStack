package com.ecommerce.EcommerceProject.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class ProductModel {
	@Id
	private long id;
	@Column(length = 500)
	private String url;
	
	private String name;
	private int price;
	@Column(length = 500)
	private String features;
	@Column(length = 500)
	private String description;
	private boolean isAvailable;
	
	public ProductModel() {}
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="main_entity_id")
	@JsonBackReference
	private MainEntityModel model;
	
	public MainEntityModel getMainEntityModel() {
		return model;
	}
	public void setMainEntityModel(MainEntityModel model) {
		this.model=model;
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
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	
	public boolean getIsAvailable() {
		return isAvailable;
	}
	public void setIsAvailable(boolean isAvailable) {
		this.isAvailable=isAvailable;
	}
	
	public void setFeatures(String features) {
		this.features=features;
	}
	public String getFeatures() {
		return features;
	}
}

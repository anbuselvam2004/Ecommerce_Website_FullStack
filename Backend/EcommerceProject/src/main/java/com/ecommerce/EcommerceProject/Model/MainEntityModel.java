package com.ecommerce.EcommerceProject.Model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class MainEntityModel {
	@Id
	private long id;
	private String url;
	private String name;
	
	
	@OneToMany(mappedBy = "model", cascade=CascadeType.ALL,orphanRemoval = true)
	@JsonManagedReference
	private List<ProductModel> products=new ArrayList<>();
	
	public void setName(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	public void setUrl(String url) {
		this.url=url;
	}
	public String getUrl() {
		return url;
	}
	
	public void setId(long id) {
		this.id=id;
	}
	public long getId() {
		return id;
	}
	
	public List<ProductModel> getProducts(){
		return products;
	}
	public void setProducts(List<ProductModel> products) {
		this.products=products;
	}
	
	public void addProduct(ProductModel p) {
		products.add(p);
		
	}
	
	public void removeProduct(ProductModel p) {
		products.remove(p);
	}
}

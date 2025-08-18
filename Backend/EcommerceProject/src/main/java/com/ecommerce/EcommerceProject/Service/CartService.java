package com.ecommerce.EcommerceProject.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ecommerce.EcommerceProject.Controller.AddTocartController;
import com.ecommerce.EcommerceProject.Dto.AddingToCart;
import com.ecommerce.EcommerceProject.Dto.ProductContainers;
import com.ecommerce.EcommerceProject.Model.Cart;
import com.ecommerce.EcommerceProject.Model.ProductModel;
import com.ecommerce.EcommerceProject.Repository.CartRepository;
import com.ecommerce.EcommerceProject.Repository.ProductModelRepository;

@Service
public class CartService {

	@Autowired
	private  CartRepository cartRepo;
	@Autowired
	private ProductModelRepository proRepo;

    
	
	public AddingToCart addTocart(AddingToCart cart) {
		Cart temp=new Cart();
		temp.setEmail(cart.getEmail());
		temp.setName(cart.getName());
		temp.setProduct_Code(cart.getId());
		cartRepo.save(temp);
		return cart;
		
	}
	public List<ProductContainers> retrievecart(String name) {
		List<Cart>data=cartRepo.findByEmail(name);
		List<ProductContainers>res=new ArrayList<>();
		for(Cart c1:data) {
			ProductContainers pro=new ProductContainers();
			System.out.println(c1.getProduct_Code());
			ProductModel p1=proRepo.findById(c1.getProduct_Code());
			pro.setAvailable(p1.getIsAvailable());
			pro.setDescription(p1.getDescription());
			pro.setFeatures(p1.getFeatures());
			pro.setId(p1.getId());
			pro.setName(p1.getName());
			pro.setPrice(p1.getPrice());
			pro.setUrl(p1.getUrl());
			res.add(pro);
			
		}
		System.out.println(res);
		return res;
	}
	
}

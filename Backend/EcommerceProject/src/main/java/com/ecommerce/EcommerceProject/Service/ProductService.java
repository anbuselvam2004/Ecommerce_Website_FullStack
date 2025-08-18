package com.ecommerce.EcommerceProject.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ecommerce.EcommerceProject.Dto.HomeScrollDto;
import com.ecommerce.EcommerceProject.Dto.ProductContainers;
import com.ecommerce.EcommerceProject.Model.MainEntityModel;
import com.ecommerce.EcommerceProject.Model.ProductModel;
import com.ecommerce.EcommerceProject.Model.User;
import com.ecommerce.EcommerceProject.Repository.ProductRepository;
import com.ecommerce.EcommerceProject.Repository.UserRepository;

@Service
public class ProductService {
	@Autowired
	private ProductRepository repo;
	
	@Autowired
	private UserRepository repository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	public MainEntityModel addProducts(MainEntityModel model) {
		
		return repo.save(model);
	}
	public List<HomeScrollDto> getHomePoducts(){
		List<MainEntityModel> req=repo.findAll();
		
		List<HomeScrollDto> res=new ArrayList<>();
		for(MainEntityModel e1: req) {
			res.add(new HomeScrollDto(e1.getId(),e1.getUrl(),e1.getName()));
		}
		
		return res;
	}
	public List<ProductContainers> getProductByName(String name){
		List<MainEntityModel> req=repo.findAll();
		List<ProductModel> data=new ArrayList<>();
		for(MainEntityModel e1:req) {
			if(e1.getName().equals(name)){
				data.addAll(e1.getProducts());
				break;
			}
		}
		List<ProductContainers> res=new ArrayList<>();
		for(ProductModel p1: data) {
			res.add(new ProductContainers(p1.getId(),p1.getUrl(),p1.getName(),p1.getPrice(),p1.getFeatures(),p1.getDescription(),p1.getIsAvailable()));
		}
		return res;
	}
	
	public ProductContainers getSoloProduct(String name,long id) {
		List<ProductContainers>req=getProductByName(name);
		ProductContainers res=null;
		for(ProductContainers p1:req) {
			if(id==p1.getId()) {
				res=p1;
				break;
			}
		}
		return res;
	}
	
	
	//user Authentication
	public User register(String email, String password,String name) {
		User u=new User();
		u.setEmail(email);
		u.setPassword(passwordEncoder.encode(password));
		u.setName(name);
		u.setName("USER");
		return repository.save(u);
	}
	
	public Optional<User> findByEmail(String email){
		return repository.findByEmail(email);
	}
	
	public Optional<User> getUser(UUID id) {
		Optional<User>user=repository.findById(id);
		return user;
	}
}

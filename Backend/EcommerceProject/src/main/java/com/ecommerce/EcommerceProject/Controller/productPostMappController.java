package com.ecommerce.EcommerceProject.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.EcommerceProject.Model.MainEntityModel;
import com.ecommerce.EcommerceProject.Service.ProductService;

@RestController
@RequestMapping("/api/add")
public class productPostMappController {
	
	
	@Autowired
	private ProductService serv;
	@PostMapping("/products")
	public ResponseEntity<?> addproducts(@RequestBody MainEntityModel model){
		System.out.println(model.getName());
		return ResponseEntity.status(HttpStatus.OK).body(serv.addProducts(model));
	}
}

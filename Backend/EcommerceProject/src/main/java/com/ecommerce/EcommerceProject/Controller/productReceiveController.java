package com.ecommerce.EcommerceProject.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.EcommerceProject.Service.ProductService;
@RestController
@RequestMapping("/api/get")
public class productReceiveController {
	@Autowired
	private ProductService service;
	@GetMapping
	public ResponseEntity<?> getProduct(){
		
		return ResponseEntity.status(HttpStatus.OK).body(service.getHomePoducts());
	}
	@GetMapping("/{product}")
	public  ResponseEntity<?> getProductByName(@PathVariable  String product){
		return ResponseEntity.status(HttpStatus.OK).body(service.getProductByName(product));
	}
	@GetMapping("/{product}/{id}")
	public ResponseEntity<?> getSoloProduct(@PathVariable String product, @PathVariable long id){
		System.out.println(product+"   "+id);
		return ResponseEntity.status(HttpStatus.OK).body(service.getSoloProduct(product, id));
	}
}

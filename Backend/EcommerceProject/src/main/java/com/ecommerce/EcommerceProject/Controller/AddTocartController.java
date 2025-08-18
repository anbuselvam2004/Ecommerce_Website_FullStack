package com.ecommerce.EcommerceProject.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.EcommerceProject.Dto.AddingToCart;
import com.ecommerce.EcommerceProject.Dto.retrieveRequestCart;
import com.ecommerce.EcommerceProject.Service.CartService;

@RestController
@RequestMapping("/addtocart")
public class AddTocartController {
	@Autowired
	private CartService serv;
	@PostMapping
	public ResponseEntity<?>addToCart(@RequestBody AddingToCart cart){
		System.out.println(cart.getEmail()+"  "+cart.getName());
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(serv.addTocart(cart));
	}
	
	@GetMapping
	public ResponseEntity<?> retrievecart(@RequestParam String email){
		//System.out.println(cart.getEmail());
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(serv.retrievecart(email));
	}
}

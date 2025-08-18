package com.ecommerce.EcommerceProject.Dto;

public class AuthResponse {
	 public String accessToken;
	    public String message;

	    public AuthResponse(String accessToken, String message) {
	        this.accessToken = accessToken;
	        this.message = message;
	    }
}

//package com.ecommerce.EcommerceProject.Config;
//
//import java.util.Date;
//import java.util.UUID;
//
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Component;
//
//import io.jsonwebtoken.Claims;
//import io.jsonwebtoken.JwtException;
//import io.jsonwebtoken.Jwts;
//import io.jsonwebtoken.SignatureAlgorithm;
//import io.jsonwebtoken.security.Keys;
//
//@Component
//public class JwtUtil {
//	@Value("${jwt.secret}")
//	private String jwtsecret;
//	@Value("${jwt.access-expiration-ms}")
//	private long accessExpirationMs;
//	
//	public String generateAccessToken(UUID userId,String email,String role) {
//		return Jwts.builder()
//				.setSubject(userId.toString())
//				.claim("email", email)
//				.claim("role", role)
//				.setIssuedAt(new Date())
//				.setExpiration(new Date(System.currentTimeMillis()+accessExpirationMs))
//				.signWith(Keys.hmacShaKeyFor(jwtsecret.getBytes()),SignatureAlgorithm.HS256)
//				.compact();
//	}
//	public UUID getUserIdFromToken(String token) {
//		Claims claims=Jwts.parserBuilder()
//			.setSigningKey(Keys.hmacShaKeyFor(jwtsecret.getBytes()))
//			.build()
//			.parseClaimsJws(token)
//			.getBody();
//		return UUID.fromString(claims.getSubject());
//		
//	}
//	
//	public boolean validateToken(String token) {
//		try {
//			Jwts.parserBuilder().setSigningKey(Keys.hmacShaKeyFor(jwtsecret.getBytes())).build();
//			return true;
//		}
//		catch(JwtException | IllegalArgumentException e) {
//			return false;
//		}
//	}
//}







package com.ecommerce.EcommerceProject.Config;

import java.util.Date;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    @Value("${jwt.secret}")
    private String jwtsecret;

    @Value("${jwt.access-expiration-ms}")
    private long accessExpirationMs;

    public String generateAccessToken(UUID userId, String email, String role) {
        return Jwts.builder()
                .setSubject(userId.toString())
                .claim("email", email)
                .claim("role", role)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + accessExpirationMs))
                .signWith(Keys.hmacShaKeyFor(jwtsecret.getBytes()), SignatureAlgorithm.HS256)
                .compact();
    }

    public UUID getUserIdFromToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(Keys.hmacShaKeyFor(jwtsecret.getBytes()))
                .build()
                .parseClaimsJws(token)
                .getBody();
        return UUID.fromString(claims.getSubject());
    }

    public String getEmailFromToken(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(Keys.hmacShaKeyFor(jwtsecret.getBytes()))
                .build()
                .parseClaimsJws(token)
                .getBody();
        return claims.get("email", String.class);
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder()
                .setSigningKey(Keys.hmacShaKeyFor(jwtsecret.getBytes()))
                .build()
                .parseClaimsJws(token); // must actually parse to validate
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }
}













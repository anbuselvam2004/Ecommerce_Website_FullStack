
package com.ecommerce.EcommerceProject.Controller;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.EcommerceProject.Config.JwtUtil;
import com.ecommerce.EcommerceProject.Dto.AuthRegisterRequest;
import com.ecommerce.EcommerceProject.Dto.AuthResponse;
import com.ecommerce.EcommerceProject.Dto.LoginRequest;
import com.ecommerce.EcommerceProject.Model.User;
import com.ecommerce.EcommerceProject.Service.ProductService;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final ProductService service;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthController(ProductService service, JwtUtil jwtUtil, PasswordEncoder passwordEncoder) {
        this.service = service;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRegisterRequest req) {
        if (service.findByEmail(req.email).isPresent()) {
            return ResponseEntity.badRequest().body("Email Already in Use");
        }
        User u = service.register(req.email, req.password, req.name);
        return ResponseEntity.ok("Registered");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req, HttpServletResponse response) {
        Optional<User> ou = service.findByEmail(req.email);
        if (ou.isEmpty()) return ResponseEntity.status(401).body("Invalid Credentials");

        User u = ou.get();
        if (!passwordEncoder.matches(req.password, u.getPassword()))
            return ResponseEntity.status(401).body("Invalid credentials");

        String accessToken = jwtUtil.generateAccessToken(u.getId(), u.getEmail(), u.getRole());

        String refreshToken = jwtUtil.generateAccessToken(u.getId(), u.getEmail(), u.getRole());
        Cookie cookie = new Cookie("refreshToken", refreshToken);
        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        cookie.setPath("/");
        cookie.setMaxAge(7 * 24 * 60 * 60);
        response.addCookie(cookie);

        return ResponseEntity.ok(new AuthResponse(accessToken, "Logged In!"));
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(401).body("Unauthorized");
        }
        return ResponseEntity.ok(authentication.getPrincipal());
    }
}


package com.ecommerce.EcommerceProject.Repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.EcommerceProject.Model.RefreshToken;
import com.ecommerce.EcommerceProject.Model.User;
@Repository
public interface RefreshTokenRepository extends JpaRepository<RefreshToken, UUID>{
	Optional<RefreshToken> findByToken(String token);
	void deleteByUser(User user);
}

package com.ecommerce.EcommerceProject.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.EcommerceProject.Model.Cart;
@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
	List<Cart> findByEmail(String email);
}

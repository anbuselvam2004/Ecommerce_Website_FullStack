package com.ecommerce.EcommerceProject.Repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.EcommerceProject.Model.User;

@Repository
public interface UserRepository extends JpaRepository<User,UUID >{
	Optional<User> findByEmail(String email);
}

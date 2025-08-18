package com.ecommerce.EcommerceProject.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.EcommerceProject.Dto.HomeScrollDto;
import com.ecommerce.EcommerceProject.Model.MainEntityModel;


@Repository
public interface ProductRepository extends JpaRepository<MainEntityModel, Long> {
	MainEntityModel findByName(String name);
}

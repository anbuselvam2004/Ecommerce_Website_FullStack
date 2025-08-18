package com.ecommerce.EcommerceProject.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.EcommerceProject.Dto.ProductContainers;
import com.ecommerce.EcommerceProject.Model.ProductModel;

@Repository
public interface ProductModelRepository extends JpaRepository<ProductModel, Long> {
	ProductModel findById(long id);
}

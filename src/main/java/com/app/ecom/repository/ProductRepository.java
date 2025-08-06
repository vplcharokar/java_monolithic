package com.app.ecom.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.app.ecom.dto.ProductReponse;
import com.app.ecom.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long>{

	List<Product> findByActiveTrue();

	@Query("SELECT p FROM PRODUCT_TABLE p WHERE p.active = true AND p.stockQuantity > 0 AND LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))")
	List<Product> searchActiveProducts(@Param("keyword") String keyword);

}

package com.app.ecom.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.ecom.dto.ProductReponse;
import com.app.ecom.dto.ProductRequest;
import com.app.ecom.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

	private final ProductService productService;

	public ProductController(ProductService product) {
		this.productService = product;
	}

	@PostMapping
	public ResponseEntity<ProductReponse> createProduct(@RequestBody ProductRequest productRequest) {

		return new ResponseEntity<>(productService.createProduct(productRequest), HttpStatus.CREATED);
	}

	@PutMapping("/{id}")
	public ResponseEntity<ProductReponse> upadateProduct(@PathVariable Long id,
			@RequestBody ProductRequest productRequest) {

		return new ResponseEntity<>(productService.upadateProduct(id, productRequest), HttpStatus.OK);
	}

	@GetMapping
	public ResponseEntity<List<ProductReponse>> getProduct(){
		
		return  ResponseEntity.ok(productService.getAllProducts());
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
		boolean deleted=productService.deleteProduct(id);
		return  deleted ? ResponseEntity.noContent().build():ResponseEntity.notFound().build();
	}
	
	@GetMapping("/search")
	public ResponseEntity<List<ProductReponse>> searchProduct(@RequestParam String keyword){
		return ResponseEntity.ok(productService.searchProducts(keyword));
	}

}

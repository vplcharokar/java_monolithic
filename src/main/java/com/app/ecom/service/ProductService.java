package com.app.ecom.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.app.ecom.dto.ProductReponse;
import com.app.ecom.dto.ProductRequest;
import com.app.ecom.model.Product;
import com.app.ecom.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

	private final ProductRepository productRepository;
	
	public ProductReponse createProduct(ProductRequest productRequest) {
		Product product=new Product();
		updateProductFromRequest(product,productRequest);
	    Product savedProduct = productRepository.save(product);
	    return mapToProductResponse(savedProduct);
	}

	private ProductReponse mapToProductResponse(Product savedProduct) {
		ProductReponse productReponse=new ProductReponse();
		productReponse.setProductId(savedProduct.getProductId());
		productReponse.setName(savedProduct.getName());
		productReponse.setActive(savedProduct.getActive());
		productReponse.setCategory(savedProduct.getCategory());
		productReponse.setDescription(savedProduct.getDescription());
		productReponse.setPrice(savedProduct.getPrice());
		productReponse.setImageUrl(savedProduct.getImageUrl());
		productReponse.setStockQuantity(savedProduct.getStockQuantity());
		return productReponse;
	}

	private void updateProductFromRequest(Product product, ProductRequest productRequest) {

		product.setName(productRequest.getName());
		product.setCategory(productRequest.getCategory());
		product.setDescription(productRequest.getDescription());
		product.setPrice(productRequest.getPrice());
		product.setImageUrl(productRequest.getImageUrl());	
		product.setStockQuantity(productRequest.getStockQuantity());

		}

	public ProductReponse upadateProduct(Long id, ProductRequest productRequest) {
	return	productRepository.findById(id).map(existingProduct->{
			updateProductFromRequest(existingProduct,productRequest);
			Product savedProduct=productRepository.save(existingProduct);
			return mapToProductResponse(savedProduct);
		}).orElseThrow(()->new RuntimeException("Product not found : "+id));
	}

	public List<ProductReponse> getAllProducts() {
		// TODO Auto-generated method stub
		return productRepository.findByActiveTrue().stream()
				.map(this::mapToProductResponse).collect(Collectors.toList());
	}

	public boolean deleteProduct(Long id) {
      return productRepository.findById(id)
    		 .map(product->{
    			 product.setActive(false);
    			 productRepository.save(product);
    			 return true;
    		 }).orElse(false);
	}

	public List<ProductReponse> searchProducts(String keyword) {
		// TODO Auto-generated method stub
		return productRepository.searchActiveProducts(keyword).stream()
				.map(this::mapToProductResponse)
				.collect(Collectors.toList());
	}



}

package com.app.ecom.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ProductReponse {
	private Long productId;
	private String name;
	private String description;
	private BigDecimal price;
	private Integer stockQuantity;
	private String category;
	private String imageUrl;
	private Boolean active;
}

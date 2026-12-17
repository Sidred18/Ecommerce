package com.ecommerce.dto;

import java.math.BigDecimal;

public record CartItemResponse(Long id, Long productId, String productName, BigDecimal price, Long quantity, BigDecimal subTotal) {
	
}

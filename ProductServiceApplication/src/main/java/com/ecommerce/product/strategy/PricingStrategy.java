package com.ecommerce.product.strategy;

import java.math.BigDecimal;

public interface PricingStrategy {
	
	BigDecimal calculatePrice(BigDecimal basePrice, int quantity);
	

}

package com.ecommerce.product.strategy;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

@Component
public class BulkDiscountPricingStrategy implements PricingStrategy{
	
private static final BigDecimal DISCOUNT_RATE = new BigDecimal("0.10"); // 10% discount
    
    @Override
    public BigDecimal calculatePrice(BigDecimal basePrice, int quantity) {
        if (quantity >= 10) {
            BigDecimal total = basePrice.multiply(BigDecimal.valueOf(quantity));
            return total.subtract(total.multiply(DISCOUNT_RATE));
        }
        return basePrice.multiply(BigDecimal.valueOf(quantity));
    }
}


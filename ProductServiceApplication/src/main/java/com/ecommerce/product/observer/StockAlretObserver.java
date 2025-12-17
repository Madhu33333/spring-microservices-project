package com.ecommerce.product.observer;

import org.springframework.stereotype.Component;

import com.ecommerce.product.model.Product;

@Component
public class StockAlretObserver implements ProductObserver{
	
	 @Override
	    public void update(Product product, String event) {
	        if ("LOW_STOCK".equals(event) && product.getStockQuantity() < 10) {
	            System.out.println("ALERT: Product " + product.getName() + 
	                             " is running low on stock. Current quantity: " + 
	                             product.getStockQuantity());
	        }
	 }

}

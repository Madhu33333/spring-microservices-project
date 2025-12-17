package com.ecommerce.product.observer;

import com.ecommerce.product.model.Product;

public interface ProductObserver {
	
	 void update(Product product, String event);

}

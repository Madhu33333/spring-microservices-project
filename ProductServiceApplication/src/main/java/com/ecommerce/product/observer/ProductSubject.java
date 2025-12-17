package com.ecommerce.product.observer;

import java.util.ArrayList;
import java.util.List;

public class ProductSubject {
	
	private List<ProductObserver> observers = new ArrayList<>();

    public void attach(ProductObserver observer) {
        observers.add(observer);
    }

    public void detach(ProductObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers(com.ecommerce.product.model.Product product, String event) {
        observers.forEach(observer -> observer.update(product, event));
    }

}

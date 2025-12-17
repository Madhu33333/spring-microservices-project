package com.ecommerce.payment.strategy;

import org.springframework.stereotype.Component;

import com.ecommerce.payment.model.PaymentMethod;

@Component
public class CreditCardProcessor implements PaymentProcessor{
	
	@Override
    public boolean processPayment(Long orderId, Long userId, java.math.BigDecimal amount) {
        // Simulate payment processing
        System.out.println("Processing credit card payment for order: " + orderId);
        return true; // Simulated success
    }

    @Override
    public PaymentMethod getSupportedMethod() {
        return PaymentMethod.CREDIT_CARD;
    }


}

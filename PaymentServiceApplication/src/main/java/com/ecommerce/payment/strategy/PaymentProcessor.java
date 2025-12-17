package com.ecommerce.payment.strategy;

import java.math.BigDecimal;

import com.ecommerce.payment.model.PaymentMethod;

public interface PaymentProcessor {

	boolean processPayment(Long orderId, Long userId, BigDecimal amount);
    PaymentMethod getSupportedMethod();

}

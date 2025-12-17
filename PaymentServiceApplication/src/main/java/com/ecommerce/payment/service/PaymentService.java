package com.ecommerce.payment.service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.payment.dto.PaymentRequest;
import com.ecommerce.payment.dto.PaymentResponse;
import com.ecommerce.payment.model.Payment;
import com.ecommerce.payment.model.PaymentMethod;
import com.ecommerce.payment.model.PaymentStatus;
import com.ecommerce.payment.repository.PaymentRepository;
import com.ecommerce.payment.strategy.PaymentProcessor;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class PaymentService {
	
	private final PaymentRepository paymentRepository;
    private final Map<PaymentMethod, PaymentProcessor> processors;

    @Autowired
    public PaymentService(PaymentRepository paymentRepository,
                         List<PaymentProcessor> paymentProcessors) {
        this.paymentRepository = paymentRepository;
        this.processors = paymentProcessors.stream()
                .collect(Collectors.toMap(
                    PaymentProcessor::getSupportedMethod,
                    Function.identity()
                ));
    }

    public PaymentResponse processPayment(PaymentRequest request) {
        Payment payment = new Payment();
        payment.setOrderId(request.getOrderId());
        payment.setUserId(request.getUserId());
        payment.setAmount(request.getAmount());
        payment.setPaymentMethod(PaymentMethod.valueOf(request.getPaymentMethod()));
        payment.setStatus(PaymentStatus.PENDING);

        PaymentProcessor processor = processors.get(payment.getPaymentMethod());
        if (processor == null) {
            payment.setStatus(PaymentStatus.FAILED);
            paymentRepository.save(payment);
            return createFailureResponse("Unsupported payment method");
        }
        
        boolean success = processor.processPayment(
                request.getOrderId(),
                request.getUserId(),
                request.getAmount()
            );

            if (success) {
                payment.setStatus(PaymentStatus.SUCCESS);
                paymentRepository.save(payment);
                return createSuccessResponse(payment.getTransactionId());
            } else {
                payment.setStatus(PaymentStatus.FAILED);
                paymentRepository.save(payment);
                return createFailureResponse("Payment processing failed");
            }
        }

        private PaymentResponse createSuccessResponse(String transactionId) {
            PaymentResponse response = new PaymentResponse();
            response.setSuccess(true);
            response.setTransactionId(transactionId);
            response.setMessage("Payment processed successfully");
            return response;
        }
        
        private PaymentResponse createFailureResponse(String message) {
            PaymentResponse response = new PaymentResponse();
            response.setSuccess(false);
            response.setMessage(message);
            return response;
        }

        public List<Payment> getPaymentsByOrderId(Long orderId) {
            return paymentRepository.findByOrderId(orderId);
        }

        public List<Payment> getPaymentsByUserId(Long userId) {
            return paymentRepository.findByUserId(userId);
        }

}

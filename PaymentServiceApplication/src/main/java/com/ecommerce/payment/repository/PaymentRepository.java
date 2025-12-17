package com.ecommerce.payment.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.payment.model.Payment;
import com.ecommerce.payment.model.PaymentStatus;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long>{
	
	 List<Payment> findByOrderId(Long orderId);
	    List<Payment> findByUserId(Long userId);
	    List<Payment> findByStatus(PaymentStatus status);


}

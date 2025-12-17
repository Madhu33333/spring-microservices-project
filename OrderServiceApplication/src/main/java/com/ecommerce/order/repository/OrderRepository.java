package com.ecommerce.order.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.order.model.Order;
import com.ecommerce.order.model.OrderStatus;

public interface OrderRepository  extends JpaRepository<Order, Long>{
	
	List<Order> findByUserId(Long userId);
    List<Order> findByStatus(OrderStatus status);

}

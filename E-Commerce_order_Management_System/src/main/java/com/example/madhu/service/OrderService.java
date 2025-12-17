package com.example.madhu.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.madhu.controller.OrderStatus;
import com.example.madhu.dto.OrderRepository;

import jakarta.persistence.criteria.Order;

@Service
public class OrderService {
	
	@Autowired
	private OrderRepository orderrepository;
	
	public Order createOrder(Order order) {
		order.setStatus(OrderStatus.class);
		return orderrepository.save(order);
		
	}
	public List<Order> getOrder(){
		return orderrepository.findAll();
	}
	public Order updateOrderStatus(Long id , OrderStatus status) {
		Order order = orderrepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Order not found"));
		order.OrderStatus(status);
		return orderrepository.save(order);
	}
	

}

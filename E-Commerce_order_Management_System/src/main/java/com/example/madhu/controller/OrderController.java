package com.example.madhu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.madhu.service.OrderService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.persistence.criteria.Order;

@RestController
public class OrderController {
	@Autowired
	private OrderService orderservice;
	@PostMapping("/save")
	public ResponseEntity<Order> createOrder(@RequestBody Order order){
		return ResponseEntity.ok(orderservice.createOrder(order));
	}
	
	@GetMapping
	public ResponseEntity<List<Order>> getOrder(){
		return ResponseEntity.ok(orderservice.getOrder());
	}
	
	@PutMapping
public ResponseEntity<Order> updateOrderStatus(@PathVariable Long id,@RequestParam OrderStatus status){
	return ResponseEntity.ok(orderservice.updateOrderStatus(id, status));
}
}

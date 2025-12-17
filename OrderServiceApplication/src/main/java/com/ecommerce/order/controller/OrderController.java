package com.ecommerce.order.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.order.dto.OrderDTO;
import com.ecommerce.order.dto.OrderRequest;
import com.ecommerce.order.model.OrderStatus;
import com.ecommerce.order.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
	
	 private final OrderService orderService;

	    @Autowired
	    public OrderController(OrderService orderService) {
	        this.orderService = orderService;
	    }

	    @PostMapping
	    public ResponseEntity<OrderDTO> createOrder(@RequestBody OrderRequest request) {
	        OrderDTO response = orderService.createOrder(request);
	        return ResponseEntity.ok(response);
	    }


	    @GetMapping("/{id}")
	    public ResponseEntity<OrderDTO> getOrderById(@PathVariable Long id) {
	        OrderDTO order = orderService.getOrderById(id);
	        return ResponseEntity.ok(order);
	    }

	    @GetMapping("/user/{userId}")
	    public ResponseEntity<List<OrderDTO>> getOrdersByUserId(@PathVariable Long userId) {
	        List<OrderDTO> orders = orderService.getOrdersByUserId(userId);
	        return ResponseEntity.ok(orders);
	    }
	    
	    @GetMapping
	    public ResponseEntity<List<OrderDTO>> getAllOrders() {
	        List<OrderDTO> orders = orderService.getAllOrders();
	        return ResponseEntity.ok(orders);
	    }

	    @PutMapping("/{id}/status")
	    public ResponseEntity<OrderDTO> updateOrderStatus(@PathVariable Long id,
	                                                      @RequestParam OrderStatus status) {
	        OrderDTO order = orderService.updateOrderStatus(id, status);
	        return ResponseEntity.ok(order);
	    }

}

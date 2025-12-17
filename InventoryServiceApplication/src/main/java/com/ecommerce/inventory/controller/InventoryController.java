package com.ecommerce.inventory.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.inventory.model.Inventory;
import com.ecommerce.inventory.service.InventoryService;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
	
	 private final InventoryService inventoryService;

	    @Autowired
	    public InventoryController(InventoryService inventoryService) {
	        this.inventoryService = inventoryService;
	    }

	    @GetMapping("/product/{productId}")
	    public ResponseEntity<Inventory> getInventory(@PathVariable Long productId) {
	        try {
	            Inventory inventory = inventoryService.getInventoryByProductId(productId);
	            return ResponseEntity.ok(inventory);
	        } catch (RuntimeException e) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	        }
	    }

	    @PutMapping("/product/{productId}")
	    public ResponseEntity<Inventory> updateInventory(@PathVariable Long productId,
	                                                     @RequestParam Integer quantity) {
	        Inventory inventory = inventoryService.updateInventory(productId, quantity);
	        return ResponseEntity.ok(inventory);
	    }

	    @PostMapping("/reserve")
	    public ResponseEntity<Boolean> reserveInventory(@RequestParam Long productId,
	                                                     @RequestParam Integer quantity) {
	        boolean reserved = inventoryService.reserveInventory(productId, quantity);
	        if (reserved) {
	            return ResponseEntity.ok(true);
	        } else {
	            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(false);
	        }
	    }

}

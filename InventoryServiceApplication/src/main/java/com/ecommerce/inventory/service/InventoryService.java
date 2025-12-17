package com.ecommerce.inventory.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.inventory.model.Inventory;
import com.ecommerce.inventory.repository.InventoryRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class InventoryService {
	
	 private final InventoryRepository inventoryRepository;

	    @Autowired
	    public InventoryService(InventoryRepository inventoryRepository) {
	        this.inventoryRepository = inventoryRepository;
	    }

	    public Inventory updateInventory(Long productId, Integer quantity) {
	        Inventory inventory = inventoryRepository.findByProductId(productId)
	                .orElseGet(() -> {
	                    Inventory newInventory = new Inventory();
	                    newInventory.setProductId(productId);
	                    return newInventory;
	                });
	        
	        inventory.setQuantity(quantity);
	        return inventoryRepository.save(inventory);
	    }
	    public Inventory getInventoryByProductId(Long productId) {
	        return inventoryRepository.findByProductId(productId)
	                .orElseThrow(() -> new RuntimeException("Inventory not found for product: " + productId));
	    }

	    public boolean reserveInventory(Long productId, Integer quantity) {
	        Inventory inventory = inventoryRepository.findByProductId(productId)
	                .orElseThrow(() -> new RuntimeException("Inventory not found"));
	        
	        int available = inventory.getQuantity() - (inventory.getReservedQuantity() != null ? 
	                                                    inventory.getReservedQuantity() : 0);
	        if (available >= quantity) {
	            inventory.setReservedQuantity(
	                (inventory.getReservedQuantity() != null ? inventory.getReservedQuantity() : 0) + quantity
	            );
	            inventoryRepository.save(inventory);
	            return true;
	        }
	        return false;
	    }
	}
	


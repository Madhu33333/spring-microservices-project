package com.ecommerce.product.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.ecommerce.product.dto.ProductDTO;
import com.ecommerce.product.model.Product;
import com.ecommerce.product.model.ProductStatus;
import com.ecommerce.product.observer.ProductSubject;
import com.ecommerce.product.observer.StockAlretObserver;
import com.ecommerce.product.repository.ProductRepository;
import com.ecommerce.product.strategy.PricingStrategy;

import jakarta.transaction.Transactional;


@Service
@Transactional
public class ProductService {
	
	 private final ProductRepository productRepository;
	    private final PricingStrategy pricingStrategy;
	    private final ProductSubject productSubject;
	    private final StockAlretObserver stockAlertObserver;

	    @Autowired
	    public ProductService(ProductRepository productRepository,
	                       PricingStrategy pricingStrategy,
	                        StockAlretObserver stockAlertObserver) {
	        this.productRepository = productRepository;
	        this.pricingStrategy = pricingStrategy;
	        this.stockAlertObserver = stockAlertObserver;
	        this.productSubject = new ProductSubject();
	        this.productSubject.attach(stockAlertObserver);
	    }

	    public ProductDTO createProduct(ProductDTO productDTO) {
	        Product product = new Product();
	        product.setName(productDTO.getName());
	        product.setDescription(productDTO.getDescription());
	        product.setPrice(productDTO.getPrice());
	        product.setStockQuantity(productDTO.getStockQuantity());
	        product.setCategory(productDTO.getCategory());
	        product.setBrand(productDTO.getBrand());
	        product.setImageUrl(productDTO.getImageUrl());
	        product.setStatus(productDTO.getStatus() != null ? 
	                         productDTO.getStatus() : ProductStatus.ACTIVE);
	    
	    Product saved = productRepository.save(product);
        productSubject.notifyObservers(saved, "CREATED");
        
        return toDTO(saved);
    }

    public ProductDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return toDTO(product);
    }

    public List<ProductDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<ProductDTO> getProductsByCategory(String category) {
        return productRepository.findByCategory(category).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<ProductDTO> searchProducts(String keyword) {
        return productRepository.searchProducts(keyword).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ProductDTO updateProduct(Long id, ProductDTO productDTO) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        
        product.setName(productDTO.getName());
        product.setDescription(productDTO.getDescription());
        product.setPrice(productDTO.getPrice());
        product.setStockQuantity(productDTO.getStockQuantity());
        product.setCategory(productDTO.getCategory());
        product.setBrand(productDTO.getBrand());
        product.setImageUrl(productDTO.getImageUrl());
        product.setStatus(productDTO.getStatus());

        Product updated = productRepository.save(product);
        
        if (updated.getStockQuantity() < 10) {
            productSubject.notifyObservers(updated, "LOW_STOCK");
        }
        
        return toDTO(updated);
    }

    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setStatus(ProductStatus.DISCONTINUED);
        productRepository.save(product);
    }

    public BigDecimal calculateTotalPrice(Long productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return pricingStrategy.calculatePrice(product.getPrice(), quantity);
    }

    public List<ProductDTO> getLowStockProducts() {
        return productRepository.findByStockQuantityLessThan(10).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private ProductDTO toDTO(Product product) {
        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stockQuantity(product.getStockQuantity())
                .category(product.getCategory())
                .brand(product.getBrand())
                .imageUrl(product.getImageUrl())
                .status(product.getStatus())
                .build();
    }
}

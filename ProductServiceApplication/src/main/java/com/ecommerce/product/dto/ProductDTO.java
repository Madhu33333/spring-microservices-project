package com.ecommerce.product.dto;

import java.math.BigDecimal;

import com.ecommerce.product.model.ProductStatus;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProductDTO {
	
private Long id;
    
    @NotBlank(message = "Product name is required")
    private String name;
    
    private String description;
    
    @NotNull(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    private BigDecimal price;
    
    @NotNull(message = "Stock quantity is required")
    private Integer stockQuantity;
    
    private String category;
    private String brand;
    private String imageUrl;
    private ProductStatus status;
    
 // Builder Pattern
    public static ProductDTOBuilder builder() {
        return new ProductDTOBuilder();
    }

    public static class ProductDTOBuilder {
        private ProductDTO dto = new ProductDTO();

        public ProductDTOBuilder id(Long id) {
            dto.id = id;
            return this;
        }

        public ProductDTOBuilder name(String name) {
            dto.name = name;
            return this;
        }

        public ProductDTOBuilder description(String description) {
            dto.description = description;
            return this;
        }

        public ProductDTOBuilder price(BigDecimal price) {
            dto.price = price;
            return this;
        }
        
        public ProductDTOBuilder stockQuantity(Integer stockQuantity) {
            dto.stockQuantity = stockQuantity;
            return this;
        }

        public ProductDTOBuilder category(String category) {
            dto.category = category;
            return this;
        }

        public ProductDTOBuilder brand(String brand) {
            dto.brand = brand;
            return this;
        }

        public ProductDTOBuilder imageUrl(String imageUrl) {
            dto.imageUrl = imageUrl;
            return this;
        }

        public ProductDTOBuilder status(ProductStatus status) {
            dto.status = status;
            return this;
        }
        
        public ProductDTO build() {
            return dto;
        }
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public Integer getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public ProductStatus getStatus() { return status; }
    public void setStatus(ProductStatus status) { this.status = status; }


}

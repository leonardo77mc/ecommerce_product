package com.ecommerce.application.dto.requests;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;

public class UpdateProductRequest {
    private String name;
    private String description;
    
    @Positive(message = "El precio debe ser un valor positivo")
    private Double price;
    
    @Min(value = 0, message = "El stock no puede ser un valor negativo")
    private Integer stock;
    
    private String category;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
}
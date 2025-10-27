package com.ecommerce.application.dto.responses;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "#{messageSource.getMessage('schema.product.response.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}")
public class ProductResponse {
    
    @Schema(description = "#{messageSource.getMessage('field.product.id.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            example = "1")
    private Long id;
    
    @Schema(description = "#{messageSource.getMessage('field.product.name.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            example = "#{messageSource.getMessage('example.product.name', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}")
    private String name;
    
    @Schema(description = "#{messageSource.getMessage('field.product.description.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            example = "#{messageSource.getMessage('example.product.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}")
    private String description;
    
    @Schema(description = "#{messageSource.getMessage('field.product.price.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            example = "#{messageSource.getMessage('example.product.price', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}")
    private Double price;
    
    @Schema(description = "#{messageSource.getMessage('field.product.stock.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            example = "#{messageSource.getMessage('example.product.stock', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}")
    private Integer stock;
    
    @Schema(description = "#{messageSource.getMessage('field.product.category.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            example = "#{messageSource.getMessage('example.product.category', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}")
    private String category;

    public ProductResponse() {}

    public ProductResponse(Long id, String name, String description, Double price, Integer stock, String category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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
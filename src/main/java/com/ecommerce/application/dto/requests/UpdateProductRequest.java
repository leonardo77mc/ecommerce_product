package com.ecommerce.application.dto.requests;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;

@Schema(description = "#{messageSource.getMessage('schema.update.request.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}")
public class UpdateProductRequest {
    
    @Schema(description = "#{messageSource.getMessage('field.update.name.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            example = "#{messageSource.getMessage('example.update.name', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}")
    private String name;
    
    @Schema(description = "#{messageSource.getMessage('field.update.description.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            example = "#{messageSource.getMessage('example.update.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}")
    private String description;
    
    @Schema(description = "#{messageSource.getMessage('field.update.price.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            example = "#{messageSource.getMessage('example.update.price', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}")
    @Positive(message = "{validation.product.price.positive}")
    private Double price;
    
    @Schema(description = "#{messageSource.getMessage('field.update.stock.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            example = "#{messageSource.getMessage('example.update.stock', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}")
    @Min(value = 0, message = "{validation.product.stock.min}")
    private Integer stock;
    
    @Schema(description = "#{messageSource.getMessage('field.update.category.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            example = "#{messageSource.getMessage('example.update.category', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}")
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
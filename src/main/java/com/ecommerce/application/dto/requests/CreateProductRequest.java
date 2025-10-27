package com.ecommerce.application.dto.requests;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Schema(description = "#{messageSource.getMessage('schema.create.request.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}")
public class CreateProductRequest {
    
    @Schema(description = "#{messageSource.getMessage('field.product.name.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            example = "#{messageSource.getMessage('example.product.name', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            required = true)
    @NotBlank(message = "{validation.product.name.required}")
    private String name;

    @Schema(description = "#{messageSource.getMessage('field.product.description.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            example = "#{messageSource.getMessage('example.product.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}")
    @NotBlank(message = "{validation.product.description.required}")
    private String description;

    @Schema(description = "#{messageSource.getMessage('field.product.price.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            example = "#{messageSource.getMessage('example.product.price', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            required = true)
    @NotNull(message = "{validation.product.price.positive}")
    @Positive(message = "{validation.product.price.positive}")
    private Double price;

    @Schema(description = "#{messageSource.getMessage('field.product.stock.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            example = "#{messageSource.getMessage('example.product.stock', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            required = true)
    @NotNull(message = "{validation.product.stock.min}")
    @Min(value = 0, message = "{validation.product.stock.min}")
    private Integer stock;

    @Schema(description = "#{messageSource.getMessage('field.product.category.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            example = "#{messageSource.getMessage('example.product.category', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
            required = true)
    @NotBlank(message = "{validation.product.category.required}")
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
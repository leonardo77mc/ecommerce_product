package com.ecommerce.application.dto.responses;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProductResponseTest {

    @Test
    void shouldCreateProductResponseWithDefaultConstructor() {
        // When
        ProductResponse response = new ProductResponse();

        // Then
        assertNotNull(response);
        assertNull(response.getId());
        assertNull(response.getName());
        assertNull(response.getDescription());
        assertNull(response.getPrice());
        assertNull(response.getStock());
        assertNull(response.getCategory());
    }

    @Test
    void shouldCreateProductResponseWithParameterizedConstructor() {
        // Given
        Long id = 1L;
        String name = "Test Product";
        String description = "Test Description";
        Double price = 99.99;
        Integer stock = 10;
        String category = "Test Category";

        // When
        ProductResponse response = new ProductResponse(id, name, description, price, stock, category);

        // Then
        assertNotNull(response);
        assertEquals(id, response.getId());
        assertEquals(name, response.getName());
        assertEquals(description, response.getDescription());
        assertEquals(price, response.getPrice());
        assertEquals(stock, response.getStock());
        assertEquals(category, response.getCategory());
    }

    @Test
    void shouldSetAndGetId() {
        // Given
        ProductResponse response = new ProductResponse();
        Long id = 1L;

        // When
        response.setId(id);

        // Then
        assertEquals(id, response.getId());
    }

    @Test
    void shouldSetAndGetName() {
        // Given
        ProductResponse response = new ProductResponse();
        String name = "Test Product";

        // When
        response.setName(name);

        // Then
        assertEquals(name, response.getName());
    }

    @Test
    void shouldSetAndGetDescription() {
        // Given
        ProductResponse response = new ProductResponse();
        String description = "Test Description";

        // When
        response.setDescription(description);

        // Then
        assertEquals(description, response.getDescription());
    }

    @Test
    void shouldSetAndGetPrice() {
        // Given
        ProductResponse response = new ProductResponse();
        Double price = 99.99;

        // When
        response.setPrice(price);

        // Then
        assertEquals(price, response.getPrice());
    }

    @Test
    void shouldSetAndGetStock() {
        // Given
        ProductResponse response = new ProductResponse();
        Integer stock = 10;

        // When
        response.setStock(stock);

        // Then
        assertEquals(stock, response.getStock());
    }

    @Test
    void shouldSetAndGetCategory() {
        // Given
        ProductResponse response = new ProductResponse();
        String category = "Test Category";

        // When
        response.setCategory(category);

        // Then
        assertEquals(category, response.getCategory());
    }

    @Test
    void shouldHandleNullValues() {
        // Given
        ProductResponse response = new ProductResponse();

        // When
        response.setId(null);
        response.setName(null);
        response.setDescription(null);
        response.setPrice(null);
        response.setStock(null);
        response.setCategory(null);

        // Then
        assertNull(response.getId());
        assertNull(response.getName());
        assertNull(response.getDescription());
        assertNull(response.getPrice());
        assertNull(response.getStock());
        assertNull(response.getCategory());
    }

    @Test
    void shouldCreateProductResponseWithNullParametersInConstructor() {
        // When
        ProductResponse response = new ProductResponse(null, null, null, null, null, null);

        // Then
        assertNotNull(response);
        assertNull(response.getId());
        assertNull(response.getName());
        assertNull(response.getDescription());
        assertNull(response.getPrice());
        assertNull(response.getStock());
        assertNull(response.getCategory());
    }
}
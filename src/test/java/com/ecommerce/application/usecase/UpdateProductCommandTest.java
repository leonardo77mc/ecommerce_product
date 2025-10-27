package com.ecommerce.application.usecase;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UpdateProductCommandTest {

    @Test
    void shouldCreateEmptyCommandWithDefaultConstructor() {
        // Given & When
        UpdateProductCommand command = new UpdateProductCommand();

        // Then
        assertNull(command.getId());
        assertNull(command.getName());
        assertNull(command.getDescription());
        assertNull(command.getPrice());
        assertNull(command.getStock());
        assertNull(command.getCategory());
    }

    @Test
    void shouldCreateCommandWithAllParametersConstructor() {
        // Given
        Long id = 1L;
        String name = "Updated Product";
        String description = "Updated Description";
        Double price = 199.99;
        Integer stock = 15;
        String category = "Electronics";

        // When
        UpdateProductCommand command = new UpdateProductCommand(id, name, description, price, stock, category);

        // Then
        assertEquals(id, command.getId());
        assertEquals(name, command.getName());
        assertEquals(description, command.getDescription());
        assertEquals(price, command.getPrice());
        assertEquals(stock, command.getStock());
        assertEquals(category, command.getCategory());
    }

    @Test
    void shouldSetAndGetId() {
        // Given
        UpdateProductCommand command = new UpdateProductCommand();
        Long expectedId = 123L;

        // When
        command.setId(expectedId);

        // Then
        assertEquals(expectedId, command.getId());
    }

    @Test
    void shouldSetAndGetName() {
        // Given
        UpdateProductCommand command = new UpdateProductCommand();
        String expectedName = "Updated Product Name";

        // When
        command.setName(expectedName);

        // Then
        assertEquals(expectedName, command.getName());
    }

    @Test
    void shouldSetAndGetDescription() {
        // Given
        UpdateProductCommand command = new UpdateProductCommand();
        String expectedDescription = "Updated Product Description";

        // When
        command.setDescription(expectedDescription);

        // Then
        assertEquals(expectedDescription, command.getDescription());
    }

    @Test
    void shouldSetAndGetPrice() {
        // Given
        UpdateProductCommand command = new UpdateProductCommand();
        Double expectedPrice = 299.99;

        // When
        command.setPrice(expectedPrice);

        // Then
        assertEquals(expectedPrice, command.getPrice());
    }

    @Test
    void shouldSetAndGetStock() {
        // Given
        UpdateProductCommand command = new UpdateProductCommand();
        Integer expectedStock = 50;

        // When
        command.setStock(expectedStock);

        // Then
        assertEquals(expectedStock, command.getStock());
    }

    @Test
    void shouldSetAndGetCategory() {
        // Given
        UpdateProductCommand command = new UpdateProductCommand();
        String expectedCategory = "Home & Garden";

        // When
        command.setCategory(expectedCategory);

        // Then
        assertEquals(expectedCategory, command.getCategory());
    }

    @Test
    void shouldHandleNullValues() {
        // Given
        UpdateProductCommand command = new UpdateProductCommand();

        // When
        command.setId(null);
        command.setName(null);
        command.setDescription(null);
        command.setPrice(null);
        command.setStock(null);
        command.setCategory(null);

        // Then
        assertNull(command.getId());
        assertNull(command.getName());
        assertNull(command.getDescription());
        assertNull(command.getPrice());
        assertNull(command.getStock());
        assertNull(command.getCategory());
    }

    @Test
    void shouldHandleZeroAndNegativeValues() {
        // Given
        UpdateProductCommand command = new UpdateProductCommand();

        // When
        command.setId(0L);
        command.setPrice(0.0);
        command.setStock(0);

        // Then
        assertEquals(0L, command.getId());
        assertEquals(0.0, command.getPrice());
        assertEquals(0, command.getStock());

        // When setting negative values
        command.setId(-1L);
        command.setPrice(-10.0);
        command.setStock(-5);

        // Then
        assertEquals(-1L, command.getId());
        assertEquals(-10.0, command.getPrice());
        assertEquals(-5, command.getStock());
    }

    @Test
    void shouldHandleEmptyStrings() {
        // Given
        UpdateProductCommand command = new UpdateProductCommand();

        // When
        command.setName("");
        command.setDescription("");
        command.setCategory("");

        // Then
        assertEquals("", command.getName());
        assertEquals("", command.getDescription());
        assertEquals("", command.getCategory());
    }

    @Test
    void shouldHandleLargeIdValues() {
        // Given
        UpdateProductCommand command = new UpdateProductCommand();
        Long largeId = Long.MAX_VALUE;

        // When
        command.setId(largeId);

        // Then
        assertEquals(largeId, command.getId());
    }

    @Test
    void shouldCreateCommandWithPartialData() {
        // Given
        Long id = 42L;
        String name = "Partial Product";

        // When
        UpdateProductCommand command = new UpdateProductCommand();
        command.setId(id);
        command.setName(name);

        // Then
        assertEquals(id, command.getId());
        assertEquals(name, command.getName());
        assertNull(command.getDescription());
        assertNull(command.getPrice());
        assertNull(command.getStock());
        assertNull(command.getCategory());
    }
}
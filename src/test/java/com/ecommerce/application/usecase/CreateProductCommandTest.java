package com.ecommerce.application.usecase;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CreateProductCommandTest {

    @Test
    void shouldCreateEmptyCommandWithDefaultConstructor() {
        // Given & When
        CreateProductCommand command = new CreateProductCommand();

        // Then
        assertNull(command.getName());
        assertNull(command.getDescription());
        assertNull(command.getPrice());
        assertNull(command.getStock());
        assertNull(command.getCategory());
    }

    @Test
    void shouldCreateCommandWithAllParametersConstructor() {
        // Given
        String name = "Test Product";
        String description = "Test Description";
        Double price = 99.99;
        Integer stock = 10;
        String category = "Electronics";

        // When
        CreateProductCommand command = new CreateProductCommand(name, description, price, stock, category);

        // Then
        assertEquals(name, command.getName());
        assertEquals(description, command.getDescription());
        assertEquals(price, command.getPrice());
        assertEquals(stock, command.getStock());
        assertEquals(category, command.getCategory());
    }

    @Test
    void shouldSetAndGetName() {
        // Given
        CreateProductCommand command = new CreateProductCommand();
        String expectedName = "Product Name";

        // When
        command.setName(expectedName);

        // Then
        assertEquals(expectedName, command.getName());
    }

    @Test
    void shouldSetAndGetDescription() {
        // Given
        CreateProductCommand command = new CreateProductCommand();
        String expectedDescription = "Product Description";

        // When
        command.setDescription(expectedDescription);

        // Then
        assertEquals(expectedDescription, command.getDescription());
    }

    @Test
    void shouldSetAndGetPrice() {
        // Given
        CreateProductCommand command = new CreateProductCommand();
        Double expectedPrice = 149.99;

        // When
        command.setPrice(expectedPrice);

        // Then
        assertEquals(expectedPrice, command.getPrice());
    }

    @Test
    void shouldSetAndGetStock() {
        // Given
        CreateProductCommand command = new CreateProductCommand();
        Integer expectedStock = 25;

        // When
        command.setStock(expectedStock);

        // Then
        assertEquals(expectedStock, command.getStock());
    }

    @Test
    void shouldSetAndGetCategory() {
        // Given
        CreateProductCommand command = new CreateProductCommand();
        String expectedCategory = "Books";

        // When
        command.setCategory(expectedCategory);

        // Then
        assertEquals(expectedCategory, command.getCategory());
    }

    @Test
    void shouldHandleNullValues() {
        // Given
        CreateProductCommand command = new CreateProductCommand();

        // When
        command.setName(null);
        command.setDescription(null);
        command.setPrice(null);
        command.setStock(null);
        command.setCategory(null);

        // Then
        assertNull(command.getName());
        assertNull(command.getDescription());
        assertNull(command.getPrice());
        assertNull(command.getStock());
        assertNull(command.getCategory());
    }

    @Test
    void shouldHandleZeroAndNegativeValues() {
        // Given
        CreateProductCommand command = new CreateProductCommand();

        // When
        command.setPrice(0.0);
        command.setStock(0);

        // Then
        assertEquals(0.0, command.getPrice());
        assertEquals(0, command.getStock());

        // When setting negative values
        command.setPrice(-10.0);
        command.setStock(-5);

        // Then
        assertEquals(-10.0, command.getPrice());
        assertEquals(-5, command.getStock());
    }

    @Test
    void shouldHandleEmptyStrings() {
        // Given
        CreateProductCommand command = new CreateProductCommand();

        // When
        command.setName("");
        command.setDescription("");
        command.setCategory("");

        // Then
        assertEquals("", command.getName());
        assertEquals("", command.getDescription());
        assertEquals("", command.getCategory());
    }
}
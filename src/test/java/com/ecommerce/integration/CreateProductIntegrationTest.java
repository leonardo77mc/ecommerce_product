package com.ecommerce.integration;

import com.ecommerce.config.MessageConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Import(MessageConfig.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class CreateProductIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateProductEndToEndSuccessfully() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "Laptop Dell XPS 13",
                    "description": "Laptop ultrabook de alta gama para profesionales",
                    "price": 1299.99,
                    "stock": 15,
                    "category": "Computers"
                }
                """;

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.id").isNumber())
                .andExpect(jsonPath("$.name").value("Laptop Dell XPS 13"))
                .andExpect(jsonPath("$.description").value("Laptop ultrabook de alta gama para profesionales"))
                .andExpect(jsonPath("$.price").value(1299.99))
                .andExpect(jsonPath("$.stock").value(15))
                .andExpect(jsonPath("$.category").value("Computers"));
    }

    @Test
    void shouldPreventDuplicateProductNames() throws Exception {
        // Given - First product
        String firstProductRequest = """
                {
                    "name": "iPhone 15 Pro",
                    "description": "Smartphone Apple de última generación",
                    "price": 1199.99,
                    "stock": 20,
                    "category": "Smartphones"
                }
                """;

        // Create first product
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(firstProductRequest))
                .andExpect(status().isCreated());

        // Given - Second product with same name
        String duplicateProductRequest = """
                {
                    "name": "iPhone 15 Pro",
                    "description": "Otro iPhone con el mismo nombre",
                    "price": 1299.99,
                    "stock": 10,
                    "category": "Smartphones"
                }
                """;

        // When & Then - Should fail
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(duplicateProductRequest))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldCreateMultipleProductsWithDifferentNames() throws Exception {
        // Given - First product
        String firstProductRequest = """
                {
                    "name": "Samsung Galaxy S24",
                    "description": "Smartphone Android premium",
                    "price": 899.99,
                    "stock": 25,
                    "category": "Smartphones"
                }
                """;

        // Given - Second product
        String secondProductRequest = """
                {
                    "name": "Google Pixel 8",
                    "description": "Smartphone Google con IA avanzada",
                    "price": 699.99,
                    "stock": 30,
                    "category": "Smartphones"
                }
                """;

        // When & Then - Both should succeed
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(firstProductRequest))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Samsung Galaxy S24"));

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(secondProductRequest))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Google Pixel 8"));
    }

    @Test
    void shouldCreateProductWithZeroStock() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "Producto Agotado",
                    "description": "Producto temporalmente sin stock",
                    "price": 49.99,
                    "stock": 0,
                    "category": "General"
                }
                """;

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.stock").value(0))
                .andExpect(jsonPath("$.name").value("Producto Agotado"));
    }

    @Test
    void shouldCreateProductWithMinimumPrice() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "Producto Económico",
                    "description": "El producto más barato disponible",
                    "price": 0.01,
                    "stock": 100,
                    "category": "Budget"
                }
                """;

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.price").value(0.01))
                .andExpect(jsonPath("$.name").value("Producto Económico"));
    }

    @Test
    void shouldValidateRequiredFieldsEndToEnd() throws Exception {
        // Given - Missing name
        String invalidRequestBody = """
                {
                    "description": "Producto sin nombre",
                    "price": 100.00,
                    "stock": 5,
                    "category": "Test"
                }
                """;

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidRequestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldValidatePriceConstraintsEndToEnd() throws Exception {
        // Given - Negative price
        String invalidRequestBody = """
                {
                    "name": "Producto con Precio Inválido",
                    "description": "Este producto tiene precio negativo",
                    "price": -50.00,
                    "stock": 10,
                    "category": "Test"
                }
                """;

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidRequestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldValidateStockConstraintsEndToEnd() throws Exception {
        // Given - Negative stock
        String invalidRequestBody = """
                {
                    "name": "Producto con Stock Inválido",
                    "description": "Este producto tiene stock negativo",
                    "price": 25.99,
                    "stock": -5,
                    "category": "Test"
                }
                """;

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(invalidRequestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldCreateProductWithLongDescription() throws Exception {
        // Given
        String longDescription = "Esta es una descripción muy larga que contiene muchos detalles sobre el producto. " +
                "Incluye especificaciones técnicas, características especiales, garantía, y toda la información " +
                "relevante que un cliente podría necesitar para tomar una decisión de compra informada.";
        
        String requestBody = String.format("""
                {
                    "name": "Producto con Descripción Larga",
                    "description": "%s",
                    "price": 199.99,
                    "stock": 8,
                    "category": "Detailed"
                }
                """, longDescription);

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.description").value(longDescription))
                .andExpect(jsonPath("$.name").value("Producto con Descripción Larga"));
    }

    @Test
    void shouldCreateProductWithSpecialCharactersInName() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "Café Especial 100% Arábica - Edición Limitada",
                    "description": "Café premium con caracteres especiales en el nombre",
                    "price": 29.99,
                    "stock": 50,
                    "category": "Beverages"
                }
                """;

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Café Especial 100% Arábica - Edición Limitada"))
                .andExpect(jsonPath("$.category").value("Beverages"));
    }
}
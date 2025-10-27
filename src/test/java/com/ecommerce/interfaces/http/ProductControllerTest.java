package com.ecommerce.interfaces.http;

import com.ecommerce.application.dto.responses.ProductResponse;
import com.ecommerce.application.usecase.CreateProductCommand;
import com.ecommerce.application.usecase.CreateProductHandler;
import com.ecommerce.application.usecase.UpdateProductCommand;
import com.ecommerce.application.usecase.UpdateProductHandler;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.context.MessageSource;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CreateProductHandler createProductHandler;

    @MockitoBean
    private UpdateProductHandler updateProductHandler;

    @MockitoBean
    private MessageSource messageSource;

    @Test
    void shouldCreateProductSuccessfully() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "Gaming Mouse",
                    "description": "Mouse para gaming de alta precisión",
                    "price": 89.99,
                    "stock": 50,
                    "category": "Gaming"
                }
                """;

        ProductResponse expectedResponse = new ProductResponse(
                1L,
                "Gaming Mouse",
                "Mouse para gaming de alta precisión",
                89.99,
                50,
                "Gaming"
        );

        when(createProductHandler.execute(any(CreateProductCommand.class)))
                .thenReturn(expectedResponse);

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Gaming Mouse"))
                .andExpect(jsonPath("$.description").value("Mouse para gaming de alta precisión"))
                .andExpect(jsonPath("$.price").value(89.99))
                .andExpect(jsonPath("$.stock").value(50))
                .andExpect(jsonPath("$.category").value("Gaming"));
    }

    @Test
    void shouldReturnBadRequestWhenNameIsEmpty() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "",
                    "description": "Descripción válida",
                    "price": 50.00,
                    "stock": 10,
                    "category": "General"
                }
                """;

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWhenNameIsNull() throws Exception {
        // Given
        String requestBody = """
                {
                    "description": "Descripción válida",
                    "price": 50.00,
                    "stock": 10,
                    "category": "General"
                }
                """;

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWhenDescriptionIsEmpty() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "Producto Válido",
                    "description": "",
                    "price": 50.00,
                    "stock": 10,
                    "category": "General"
                }
                """;

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWhenPriceIsZero() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "Producto Válido",
                    "description": "Descripción válida",
                    "price": 0.00,
                    "stock": 10,
                    "category": "General"
                }
                """;

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWhenPriceIsNegative() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "Producto Válido",
                    "description": "Descripción válida",
                    "price": -10.00,
                    "stock": 10,
                    "category": "General"
                }
                """;

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWhenStockIsNegative() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "Producto Válido",
                    "description": "Descripción válida",
                    "price": 50.00,
                    "stock": -5,
                    "category": "General"
                }
                """;

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldAcceptZeroStock() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "Producto Sin Stock",
                    "description": "Producto temporalmente sin stock",
                    "price": 25.99,
                    "stock": 0,
                    "category": "General"
                }
                """;

        ProductResponse expectedResponse = new ProductResponse(
                2L,
                "Producto Sin Stock",
                "Producto temporalmente sin stock",
                25.99,
                0,
                "General"
        );

        when(createProductHandler.execute(any(CreateProductCommand.class)))
                .thenReturn(expectedResponse);

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.stock").value(0));
    }

    @Test
    void shouldReturnBadRequestWhenCategoryIsEmpty() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "Producto Válido",
                    "description": "Descripción válida",
                    "price": 50.00,
                    "stock": 10,
                    "category": ""
                }
                """;

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWhenRequestBodyIsEmpty() throws Exception {
        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWhenContentTypeIsNotJson() throws Exception {
        // Given
        String requestBody = "name=Test&description=Test&price=10.00&stock=5&category=Test";

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldHandleBusinessLogicException() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "Producto Duplicado",
                    "description": "Este producto ya existe",
                    "price": 100.00,
                    "stock": 5,
                    "category": "Test"
                }
                """;

        when(createProductHandler.execute(any(CreateProductCommand.class)))
                .thenThrow(new IllegalArgumentException("Ya existe un producto con el nombre: Producto Duplicado"));

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldCreateProductWithMinimumValidData() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "Producto Mínimo",
                    "description": "Descripción mínima",
                    "price": 0.01,
                    "stock": 1,
                    "category": "Test"
                }
                """;

        ProductResponse expectedResponse = new ProductResponse(
                3L,
                "Producto Mínimo",
                "Descripción mínima",
                0.01,
                1,
                "Test"
        );

        when(createProductHandler.execute(any(CreateProductCommand.class)))
                .thenReturn(expectedResponse);

        // When & Then
        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.price").value(0.01))
                .andExpect(jsonPath("$.stock").value(1));
    }

    @Test
    void shouldUpdateProductSuccessfully() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "Updated Gaming Mouse",
                    "description": "Mouse actualizado para gaming",
                    "price": 99.99,
                    "stock": 25,
                    "category": "Gaming Pro"
                }
                """;

        ProductResponse expectedResponse = new ProductResponse(
                1L,
                "Updated Gaming Mouse",
                "Mouse actualizado para gaming",
                99.99,
                25,
                "Gaming Pro"
        );

        when(updateProductHandler.execute(any(UpdateProductCommand.class)))
                .thenReturn(expectedResponse);

        // When & Then
        mockMvc.perform(put("/api/products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Updated Gaming Mouse"))
                .andExpect(jsonPath("$.description").value("Mouse actualizado para gaming"))
                .andExpect(jsonPath("$.price").value(99.99))
                .andExpect(jsonPath("$.stock").value(25))
                .andExpect(jsonPath("$.category").value("Gaming Pro"));
    }

    @Test
    void shouldUpdateProductWithEmptyName() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "",
                    "description": "Descripción válida",
                    "price": 50.00,
                    "stock": 10,
                    "category": "General"
                }
                """;

        ProductResponse expectedResponse = new ProductResponse(
                1L,
                "",
                "Descripción válida",
                50.00,
                10,
                "General"
        );

        when(updateProductHandler.execute(any(UpdateProductCommand.class)))
                .thenReturn(expectedResponse);

        // When & Then
        mockMvc.perform(put("/api/products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.name").value(""));
    }

    @Test
    void shouldReturnBadRequestWhenUpdatePriceIsNegative() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "Valid Product",
                    "description": "Descripción válida",
                    "price": -10.00,
                    "stock": 10,
                    "category": "General"
                }
                """;

        // When & Then
        mockMvc.perform(put("/api/products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldReturnBadRequestWhenUpdateStockIsNegative() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "Valid Product",
                    "description": "Descripción válida",
                    "price": 50.00,
                    "stock": -5,
                    "category": "General"
                }
                """;

        // When & Then
        mockMvc.perform(put("/api/products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldHandleUpdateBusinessLogicException() throws Exception {
        // Given
        String requestBody = """
                {
                    "name": "Valid Product",
                    "description": "Descripción válida",
                    "price": 50.00,
                    "stock": 10,
                    "category": "General"
                }
                """;

        when(updateProductHandler.execute(any(UpdateProductCommand.class)))
                .thenThrow(new IllegalArgumentException("Product not found"));

        // When & Then
        mockMvc.perform(put("/api/products/999")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andExpect(status().isBadRequest());
    }
}
package com.ecommerce.application.usecase;

import com.ecommerce.application.dto.responses.ProductResponse;
import com.ecommerce.domain.model.Product;
import com.ecommerce.domain.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.MessageSource;

import java.util.Locale;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CreateProductHandlerTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private MessageSource messageSource;

    @InjectMocks
    private CreateProductHandler createProductHandler;

    private CreateProductCommand validCommand;

    @BeforeEach
    void setUp() {
        validCommand = new CreateProductCommand(
                "Laptop Gaming",
                "Laptop para gaming de alta gama",
                1500.00,
                10,
                "Electronics"
        );
    }

    @Test
    void shouldCreateProductSuccessfully() {
        // Given
        when(productRepository.existsByName(anyString())).thenReturn(false);
        
        Product savedProduct = new Product(
                1L,
                validCommand.getName(),
                validCommand.getDescription(),
                validCommand.getPrice(),
                validCommand.getStock(),
                validCommand.getCategory()
        );
        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);

        // When
        ProductResponse response = createProductHandler.execute(validCommand);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getName()).isEqualTo("Laptop Gaming");
        assertThat(response.getDescription()).isEqualTo("Laptop para gaming de alta gama");
        assertThat(response.getPrice()).isEqualTo(1500.00);
        assertThat(response.getStock()).isEqualTo(10);
        assertThat(response.getCategory()).isEqualTo("Electronics");

        verify(productRepository).existsByName("Laptop Gaming");
        verify(productRepository).save(any(Product.class));
    }

    @Test
    void shouldThrowExceptionWhenProductNameAlreadyExists() {
        // Given
        when(productRepository.existsByName("Laptop Gaming")).thenReturn(true);
        when(messageSource.getMessage(eq("business.product.name.exists"), 
                                    eq(new Object[]{"Laptop Gaming"}), 
                                    any(Locale.class)))
                .thenReturn("Ya existe un producto con el nombre: Laptop Gaming");

        // When & Then
        assertThatThrownBy(() -> createProductHandler.execute(validCommand))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Ya existe un producto con el nombre: Laptop Gaming");

        verify(productRepository).existsByName("Laptop Gaming");
    }

    @Test
    void shouldCreateProductWithMinimumValidData() {
        // Given
        CreateProductCommand minimalCommand = new CreateProductCommand(
                "Producto Básico",
                "Descripción mínima",
                10.00,
                1,
                "General"
        );
        
        when(productRepository.existsByName(anyString())).thenReturn(false);
        
        Product savedProduct = new Product(
                2L,
                minimalCommand.getName(),
                minimalCommand.getDescription(),
                minimalCommand.getPrice(),
                minimalCommand.getStock(),
                minimalCommand.getCategory()
        );
        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);

        // When
        ProductResponse response = createProductHandler.execute(minimalCommand);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getId()).isEqualTo(2L);
        assertThat(response.getName()).isEqualTo("Producto Básico");
        assertThat(response.getPrice()).isEqualTo(10.00);
        assertThat(response.getStock()).isEqualTo(1);
    }

    @Test
    void shouldCreateProductWithZeroStock() {
        // Given
        CreateProductCommand zeroStockCommand = new CreateProductCommand(
                "Producto Sin Stock",
                "Producto temporalmente sin stock",
                25.99,
                0,
                "General"
        );
        
        when(productRepository.existsByName(anyString())).thenReturn(false);
        
        Product savedProduct = new Product(
                3L,
                zeroStockCommand.getName(),
                zeroStockCommand.getDescription(),
                zeroStockCommand.getPrice(),
                zeroStockCommand.getStock(),
                zeroStockCommand.getCategory()
        );
        when(productRepository.save(any(Product.class))).thenReturn(savedProduct);

        // When
        ProductResponse response = createProductHandler.execute(zeroStockCommand);

        // Then
        assertThat(response).isNotNull();
        assertThat(response.getStock()).isEqualTo(0);
    }

    @Test
    void shouldHandleCaseInsensitiveNameValidation() {
        // Given
        CreateProductCommand upperCaseCommand = new CreateProductCommand(
                "LAPTOP GAMING",
                "Mismo producto en mayúsculas",
                1500.00,
                5,
                "Electronics"
        );
        
        when(productRepository.existsByName("LAPTOP GAMING")).thenReturn(true);
        when(messageSource.getMessage(eq("business.product.name.exists"), 
                                    eq(new Object[]{"LAPTOP GAMING"}), 
                                    any(Locale.class)))
                .thenReturn("Ya existe un producto con el nombre: LAPTOP GAMING");

        // When & Then
        assertThatThrownBy(() -> createProductHandler.execute(upperCaseCommand))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Ya existe un producto con el nombre: LAPTOP GAMING");
    }
}
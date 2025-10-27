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
import org.springframework.context.i18n.LocaleContextHolder;

import java.util.Locale;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UpdateProductHandlerTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private MessageSource messageSource;

    @InjectMocks
    private UpdateProductHandler updateProductHandler;

    private Product existingProduct;
    private UpdateProductCommand command;

    @BeforeEach
    void setUp() {
        existingProduct = new Product(1L, "Original Product", "Original Description", 100.0, 10, "Electronics");
        command = new UpdateProductCommand(1L, "Updated Product", "Updated Description", 150.0, 15, "Home");
    }

    @Test
    void shouldUpdateProductSuccessfully() {
      
        Product updatedProduct = new Product(1L, "Updated Product", "Updated Description", 150.0, 15, "Home");
        
        when(productRepository.findById(1L)).thenReturn(Optional.of(existingProduct));
        when(productRepository.existsByName("Updated Product")).thenReturn(false);
        when(productRepository.save(any(Product.class))).thenReturn(updatedProduct);

      
        ProductResponse result = updateProductHandler.execute(command);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Updated Product", result.getName());
        assertEquals("Updated Description", result.getDescription());
        assertEquals(150.0, result.getPrice());
        assertEquals(15, result.getStock());
        assertEquals("Home", result.getCategory());

        verify(productRepository).findById(1L);
        verify(productRepository).existsByName("Updated Product");
        verify(productRepository).save(any(Product.class));
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {
        
        when(productRepository.findById(1L)).thenReturn(Optional.empty());
        when(messageSource.getMessage(eq("business.product.not.found"), any(), any(Locale.class)))
                .thenReturn("Product not found with id: 1");

        
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
                () -> updateProductHandler.execute(command));
        
        assertEquals("Product not found with id: 1", exception.getMessage());
        verify(productRepository).findById(1L);
        verify(productRepository, never()).save(any());
    }

    @Test
    void shouldThrowExceptionWhenStockIsNegative() {
     
        command.setStock(-5);
        when(productRepository.findById(1L)).thenReturn(Optional.of(existingProduct));
        when(messageSource.getMessage(eq("business.product.stock.negative"), isNull(), any(Locale.class)))
                .thenReturn("Stock cannot be negative");

       
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
                () -> updateProductHandler.execute(command));
        
        assertEquals("Stock cannot be negative", exception.getMessage());
        verify(productRepository).findById(1L);
        verify(productRepository, never()).save(any());
    }

    @Test
    void shouldThrowExceptionWhenNameAlreadyExists() {
     
        when(productRepository.findById(1L)).thenReturn(Optional.of(existingProduct));
        when(productRepository.existsByName("Updated Product")).thenReturn(true);
        when(messageSource.getMessage(eq("business.product.name.exists"), any(), any(Locale.class)))
                .thenReturn("Product name already exists: Updated Product");

       
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, 
                () -> updateProductHandler.execute(command));
        
        assertEquals("Product name already exists: Updated Product", exception.getMessage());
        verify(productRepository).findById(1L);
        verify(productRepository).existsByName("Updated Product");
        verify(productRepository, never()).save(any());
    }

    @Test
    void shouldUpdateProductWithPartialData() {

        UpdateProductCommand partialCommand = new UpdateProductCommand();
        partialCommand.setId(1L);
        partialCommand.setName("New Name");

        Product updatedProduct = new Product(1L, "New Name", "Original Description", 100.0, 10, "Electronics");
        
        when(productRepository.findById(1L)).thenReturn(Optional.of(existingProduct));
        when(productRepository.existsByName("New Name")).thenReturn(false);
        when(productRepository.save(any(Product.class))).thenReturn(updatedProduct);

        ProductResponse result = updateProductHandler.execute(partialCommand);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("New Name", result.getName());
        assertEquals("Original Description", result.getDescription()); // Should keep original
        assertEquals(100.0, result.getPrice()); // Should keep original
        assertEquals(10, result.getStock()); // Should keep original
        assertEquals("Electronics", result.getCategory()); // Should keep original

        verify(productRepository).save(argThat(product -> 
                product.name().equals("New Name") &&
                product.description().equals("Original Description") &&
                product.price().equals(100.0) &&
                product.stock().equals(10) &&
                product.category().equals("Electronics")
        ));
    }

    @Test
    void shouldNotCheckNameExistenceWhenNameIsNotChanged() {
        
        UpdateProductCommand sameNameCommand = new UpdateProductCommand();
        sameNameCommand.setId(1L);
        sameNameCommand.setName("Original Product"); // Same as existing
        sameNameCommand.setPrice(200.0);

        Product updatedProduct = new Product(1L, "Original Product", "Original Description", 200.0, 10, "Electronics");
        
        when(productRepository.findById(1L)).thenReturn(Optional.of(existingProduct));
        when(productRepository.save(any(Product.class))).thenReturn(updatedProduct);

        ProductResponse result = updateProductHandler.execute(sameNameCommand);

        assertNotNull(result);
        assertEquals(200.0, result.getPrice());
        
        verify(productRepository).findById(1L);
        verify(productRepository, never()).existsByName(anyString()); // Should not check name existence
        verify(productRepository).save(any(Product.class));
    }

    @Test
    void shouldUpdateOnlyPriceAndStock() {
   
        UpdateProductCommand priceStockCommand = new UpdateProductCommand();
        priceStockCommand.setId(1L);
        priceStockCommand.setPrice(250.0);
        priceStockCommand.setStock(25);

        Product updatedProduct = new Product(1L, "Original Product", "Original Description", 250.0, 25, "Electronics");
        
        when(productRepository.findById(1L)).thenReturn(Optional.of(existingProduct));
        when(productRepository.save(any(Product.class))).thenReturn(updatedProduct);

        ProductResponse result = updateProductHandler.execute(priceStockCommand);

        assertNotNull(result);
        assertEquals("Original Product", result.getName());
        assertEquals("Original Description", result.getDescription());
        assertEquals(250.0, result.getPrice());
        assertEquals(25, result.getStock());
        assertEquals("Electronics", result.getCategory());
    }

    @Test
    void shouldAllowZeroStock() {
        
        command.setStock(0);
        Product updatedProduct = new Product(1L, "Updated Product", "Updated Description", 150.0, 0, "Home");
        
        when(productRepository.findById(1L)).thenReturn(Optional.of(existingProduct));
        when(productRepository.existsByName("Updated Product")).thenReturn(false);
        when(productRepository.save(any(Product.class))).thenReturn(updatedProduct);

        ProductResponse result = updateProductHandler.execute(command);

        assertNotNull(result);
        assertEquals(0, result.getStock());
        verify(productRepository).save(any(Product.class));
    }
}
package com.ecommerce.infrastructure.repository;

import com.ecommerce.domain.model.Product;
import com.ecommerce.infrastructure.persistence.jpa.ProductEntity;
import com.ecommerce.infrastructure.persistence.jpa.ProductJpaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductRepositoryJpaAdapterTest {

    @Mock
    private ProductJpaRepository productJpaRepository;

    @InjectMocks
    private ProductRepositoryJpaAdapter productRepositoryJpaAdapter;

    private Product domainProduct;
    private ProductEntity productEntity;

    @BeforeEach
    void setUp() {
        domainProduct = new Product(
                null,
                "Smartphone",
                "Smartphone de última generación",
                new BigDecimal("899.99"),
                25,
                "Electronics"
        );

        productEntity = new ProductEntity();
        productEntity.setId(1L);
        productEntity.setName("Smartphone");
        productEntity.setDescription("Smartphone de última generación");
        productEntity.setPrice(new BigDecimal("899.99"));
        productEntity.setStock(25);
        productEntity.setCategory("Electronics");
    }

    @Test
    void shouldSaveProductSuccessfully() {
        // Given
        when(productJpaRepository.save(any(ProductEntity.class))).thenReturn(productEntity);

        // When
        Product savedProduct = productRepositoryJpaAdapter.save(domainProduct);

        // Then
        assertThat(savedProduct).isNotNull();
        assertThat(savedProduct.id()).isEqualTo(1L);
        assertThat(savedProduct.name()).isEqualTo("Smartphone");
        assertThat(savedProduct.description()).isEqualTo("Smartphone de última generación");
        assertThat(savedProduct.price()).isEqualTo(new BigDecimal("899.99"));
        assertThat(savedProduct.stock()).isEqualTo(25);
        assertThat(savedProduct.category()).isEqualTo("Electronics");

        verify(productJpaRepository).save(any(ProductEntity.class));
    }

    @Test
    void shouldFindProductByIdWhenExists() {
        // Given
        when(productJpaRepository.findById(1L)).thenReturn(Optional.of(productEntity));

        // When
        Optional<Product> foundProduct = productRepositoryJpaAdapter.findById(1L);

        // Then
        assertThat(foundProduct).isPresent();
        assertThat(foundProduct.get().id()).isEqualTo(1L);
        assertThat(foundProduct.get().name()).isEqualTo("Smartphone");
        assertThat(foundProduct.get().description()).isEqualTo("Smartphone de última generación");
        assertThat(foundProduct.get().price()).isEqualTo(new BigDecimal("899.99"));
        assertThat(foundProduct.get().stock()).isEqualTo(25);
        assertThat(foundProduct.get().category()).isEqualTo("Electronics");

        verify(productJpaRepository).findById(1L);
    }

    @Test
    void shouldReturnEmptyWhenProductNotFound() {
        // Given
        when(productJpaRepository.findById(999L)).thenReturn(Optional.empty());

        // When
        Optional<Product> foundProduct = productRepositoryJpaAdapter.findById(999L);

        // Then
        assertThat(foundProduct).isEmpty();
        verify(productJpaRepository).findById(999L);
    }

    @Test
    void shouldReturnTrueWhenProductNameExists() {
        // Given
        when(productJpaRepository.existsByName("Smartphone")).thenReturn(true);

        // When
        boolean exists = productRepositoryJpaAdapter.existsByName("Smartphone");

        // Then
        assertThat(exists).isTrue();
        verify(productJpaRepository).existsByName("Smartphone");
    }

    @Test
    void shouldReturnFalseWhenProductNameDoesNotExist() {
        // Given
        when(productJpaRepository.existsByName("NonExistentProduct")).thenReturn(false);

        // When
        boolean exists = productRepositoryJpaAdapter.existsByName("NonExistentProduct");

        // Then
        assertThat(exists).isFalse();
        verify(productJpaRepository).existsByName("NonExistentProduct");
    }

    @Test
    void shouldMapDomainToEntityCorrectly() {
        // Given
        Product productWithId = new Product(
                5L,
                "Tablet",
                "Tablet para trabajo",
                new BigDecimal("450.00"),
                15,
                "Electronics"
        );

        ProductEntity expectedEntity = new ProductEntity();
        expectedEntity.setId(5L);
        expectedEntity.setName("Tablet");
        expectedEntity.setDescription("Tablet para trabajo");
        expectedEntity.setPrice(new BigDecimal("450.00"));
        expectedEntity.setStock(15);
        expectedEntity.setCategory("Electronics");

        when(productJpaRepository.save(any(ProductEntity.class))).thenReturn(expectedEntity);

        // When
        Product savedProduct = productRepositoryJpaAdapter.save(productWithId);

        // Then
        assertThat(savedProduct.id()).isEqualTo(5L);
        assertThat(savedProduct.name()).isEqualTo("Tablet");
        assertThat(savedProduct.description()).isEqualTo("Tablet para trabajo");
        assertThat(savedProduct.price()).isEqualTo(new BigDecimal("450.00"));
        assertThat(savedProduct.stock()).isEqualTo(15);
        assertThat(savedProduct.category()).isEqualTo("Electronics");
    }

    @Test
    void shouldHandleNullIdWhenSaving() {
        // Given
        Product productWithoutId = new Product(
                null,
                "Headphones",
                "Auriculares inalámbricos",
                new BigDecimal("199.99"),
                50,
                "Audio"
        );

        ProductEntity savedEntity = new ProductEntity();
        savedEntity.setId(10L);
        savedEntity.setName("Headphones");
        savedEntity.setDescription("Auriculares inalámbricos");
        savedEntity.setPrice(new BigDecimal("199.99"));
        savedEntity.setStock(50);
        savedEntity.setCategory("Audio");

        when(productJpaRepository.save(any(ProductEntity.class))).thenReturn(savedEntity);

        // When
        Product savedProduct = productRepositoryJpaAdapter.save(productWithoutId);

        // Then
        assertThat(savedProduct.id()).isEqualTo(10L);
        assertThat(savedProduct.name()).isEqualTo("Headphones");
    }

    @Test
    void shouldHandleZeroStockProduct() {
        // Given
        Product zeroStockProduct = new Product(
                null,
                "Out of Stock Item",
                "Producto sin stock",
                new BigDecimal("99.99"),
                0,
                "General"
        );

        ProductEntity zeroStockEntity = new ProductEntity();
        zeroStockEntity.setId(11L);
        zeroStockEntity.setName("Out of Stock Item");
        zeroStockEntity.setDescription("Producto sin stock");
        zeroStockEntity.setPrice(new BigDecimal("99.99"));
        zeroStockEntity.setStock(0);
        zeroStockEntity.setCategory("General");

        when(productJpaRepository.save(any(ProductEntity.class))).thenReturn(zeroStockEntity);

        // When
        Product savedProduct = productRepositoryJpaAdapter.save(zeroStockProduct);

        // Then
        assertThat(savedProduct.stock()).isEqualTo(0);
        assertThat(savedProduct.id()).isEqualTo(11L);
    }
}
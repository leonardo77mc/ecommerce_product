package com.ecommerce.domain.repository;

import com.ecommerce.domain.model.Product;
import java.util.Optional;

public interface ProductRepository {
    Product save(Product product);
    Optional<Product> findById(Long id);
    boolean existsByName(String name);
}
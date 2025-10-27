package com.ecommerce.application.usecase;

import com.ecommerce.application.dto.responses.ProductResponse;
import com.ecommerce.domain.model.Product;
import com.ecommerce.domain.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateProductHandler {
    private final ProductRepository productRepository;

    public CreateProductHandler(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    public ProductResponse execute(CreateProductCommand command) {
        // Regla simple: evitar nombres duplicados
        if (productRepository.existsByName(command.getName())) {
            throw new IllegalArgumentException("Product with name already exists: " + command.getName());
        }

        Product toSave = new Product(
                null,
                command.getName(),
                command.getDescription(),
                command.getPrice(),
                command.getStock(),
                command.getCategory()
        );

        Product saved = productRepository.save(toSave);
        return new ProductResponse(
                saved.id(),
                saved.name(),
                saved.description(),
                saved.price(),
                saved.stock(),
                saved.category()
        );
    }
}
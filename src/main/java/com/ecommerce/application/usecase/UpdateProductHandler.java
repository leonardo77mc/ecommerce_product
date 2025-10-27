package com.ecommerce.application.usecase;

import com.ecommerce.application.dto.responses.ProductResponse;
import com.ecommerce.domain.model.Product;
import com.ecommerce.domain.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UpdateProductHandler {
    private final ProductRepository productRepository;

    public UpdateProductHandler(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Transactional
    public ProductResponse execute(UpdateProductCommand command) {
        

        Product existingProduct = productRepository.findById(command.getId())
                .orElseThrow(() -> new IllegalArgumentException("No se encontró el producto con ID: " + command.getId()));

       
        if (command.getStock() != null && command.getStock() < 0) {
            throw new IllegalArgumentException("El stock no puede ser un valor negativo. Valor recibido: " + command.getStock());
        }

        
        if (command.getName() != null && !command.getName().equals(existingProduct.name())) {
            if (productRepository.existsByName(command.getName())) {
                throw new IllegalArgumentException("Ya existe un producto con el nombre: " + command.getName());
            }
        }

        Product updatedProduct = new Product(
                command.getId(),
                command.getName() != null ? command.getName() : existingProduct.name(),
                command.getDescription() != null ? command.getDescription() : existingProduct.description(),
                command.getPrice() != null ? command.getPrice() : existingProduct.price(),
                command.getStock() != null ? command.getStock() : existingProduct.stock(),
                command.getCategory() != null ? command.getCategory() : existingProduct.category()
        );

        Product saved = productRepository.save(updatedProduct);
        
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
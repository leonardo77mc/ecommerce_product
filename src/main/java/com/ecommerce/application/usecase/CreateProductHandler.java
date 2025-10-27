package com.ecommerce.application.usecase;

import com.ecommerce.application.dto.responses.ProductResponse;
import com.ecommerce.domain.model.Product;
import com.ecommerce.domain.repository.ProductRepository;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateProductHandler {
    private final ProductRepository productRepository;
    private final MessageSource messageSource;

    public CreateProductHandler(ProductRepository productRepository, MessageSource messageSource) {
        this.productRepository = productRepository;
        this.messageSource = messageSource;
    }

    @Transactional
    public ProductResponse execute(CreateProductCommand command) {
        // Regla simple: evitar nombres duplicados
        if (productRepository.existsByName(command.getName())) {
            String message = messageSource.getMessage("business.product.name.exists", 
                                                    new Object[]{command.getName()}, 
                                                    LocaleContextHolder.getLocale());
            throw new IllegalArgumentException(message);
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
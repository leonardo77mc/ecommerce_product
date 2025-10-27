package com.ecommerce.application.usecase;

import com.ecommerce.application.dto.responses.ProductResponse;
import com.ecommerce.domain.model.Product;
import com.ecommerce.domain.repository.ProductRepository;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UpdateProductHandler {
    private final ProductRepository productRepository;
    private final MessageSource messageSource;

    public UpdateProductHandler(ProductRepository productRepository, MessageSource messageSource) {
        this.productRepository = productRepository;
        this.messageSource = messageSource;
    }

    @Transactional
    public ProductResponse execute(UpdateProductCommand command) {
        

        Product existingProduct = productRepository.findById(command.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                    messageSource.getMessage("business.product.not.found", 
                                           new Object[]{command.getId()}, 
                                           LocaleContextHolder.getLocale())
                ));

       
        if (command.getStock() != null && command.getStock() < 0) {
            String message = messageSource.getMessage("business.product.stock.negative", 
                                                    null, 
                                                    LocaleContextHolder.getLocale());
            throw new IllegalArgumentException(message);
        }

        
        if (command.getName() != null && !command.getName().equals(existingProduct.name())) {
            if (productRepository.existsByName(command.getName())) {
                String message = messageSource.getMessage("business.product.name.exists", 
                                                        new Object[]{command.getName()}, 
                                                        LocaleContextHolder.getLocale());
                throw new IllegalArgumentException(message);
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
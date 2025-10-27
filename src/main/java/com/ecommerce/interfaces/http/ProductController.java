package com.ecommerce.interfaces.http;

import com.ecommerce.application.dto.requests.CreateProductRequest;
import com.ecommerce.application.dto.responses.ProductResponse;
import com.ecommerce.application.usecase.CreateProductCommand;
import com.ecommerce.application.usecase.CreateProductHandler;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class ProductController {

    private final CreateProductHandler createProductHandler;

    public ProductController(CreateProductHandler createProductHandler) {
        this.createProductHandler = createProductHandler;
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("API is working!");
    }

    @PostMapping
    public ResponseEntity<ProductResponse> create(@Validated @RequestBody CreateProductRequest request) {
        System.out.println("=== REQUEST RECEIVED ===");
        System.out.println("Product name: " + request.getName());
        
        CreateProductCommand command = new CreateProductCommand(
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getStock(),
                request.getCategory()
        );
        
        System.out.println("=== EXECUTING HANDLER ===");
        ProductResponse response = createProductHandler.execute(command);
        System.out.println("=== RESPONSE CREATED ===");
        
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
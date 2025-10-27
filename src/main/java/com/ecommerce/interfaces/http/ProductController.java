package com.ecommerce.interfaces.http;

import com.ecommerce.application.dto.requests.CreateProductRequest;
import com.ecommerce.application.dto.requests.UpdateProductRequest;
import com.ecommerce.application.dto.responses.ProductResponse;
import com.ecommerce.application.usecase.CreateProductCommand;
import com.ecommerce.application.usecase.CreateProductHandler;
import com.ecommerce.application.usecase.UpdateProductCommand;
import com.ecommerce.application.usecase.UpdateProductHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
@Tag(name = "#{messageSource.getMessage('api.tag.products.name', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", 
     description = "#{messageSource.getMessage('api.tag.products.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}")
public class ProductController {

    private final CreateProductHandler createProductHandler;
    private final UpdateProductHandler updateProductHandler;
    private final MessageSource messageSource;

    public ProductController(CreateProductHandler createProductHandler, 
                           UpdateProductHandler updateProductHandler,
                           MessageSource messageSource) {
        this.createProductHandler = createProductHandler;
        this.updateProductHandler = updateProductHandler;
        this.messageSource = messageSource;
    }

    @PostMapping
    @Operation(
            summary = "#{messageSource.getMessage('operation.create.product.summary', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}",
            description = "#{messageSource.getMessage('operation.create.product.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "#{messageSource.getMessage('response.201.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ProductResponse.class),
                            examples = @ExampleObject(
                                    name = "#{messageSource.getMessage('example.product.created.name', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}",
                                    value = "#{messageSource.getMessage('example.product.created.value', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "#{messageSource.getMessage('response.400.create.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}",
                    content = @Content(
                            mediaType = "application/json",
                            examples = {
                                    @ExampleObject(
                                            name = "#{messageSource.getMessage('example.error.duplicate.name.name', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}",
                                            value = "#{messageSource.getMessage('example.error.duplicate.name.value', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}"
                                    ),
                                    @ExampleObject(
                                            name = "#{messageSource.getMessage('example.error.invalid.price.name', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}",
                                            value = "#{messageSource.getMessage('example.error.invalid.price.value', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}"
                                    )
                            }
                    )
            )
    })
    public ResponseEntity<ProductResponse> create(
            @Parameter(description = "#{messageSource.getMessage('parameter.create.request.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", required = true)
            @Validated @RequestBody CreateProductRequest request) {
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

    @PutMapping("/{id}")
    @Operation(
            summary = "#{messageSource.getMessage('operation.update.product.summary', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}",
            description = "#{messageSource.getMessage('operation.update.product.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "#{messageSource.getMessage('response.200.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ProductResponse.class),
                            examples = @ExampleObject(
                                    name = "#{messageSource.getMessage('example.product.updated.name', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}",
                                    value = "#{messageSource.getMessage('example.product.updated.value', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "#{messageSource.getMessage('response.400.update.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}",
                    content = @Content(
                            mediaType = "application/json",
                            examples = {
                                    @ExampleObject(
                                            name = "#{messageSource.getMessage('example.error.negative.stock.name', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}",
                                            value = "#{messageSource.getMessage('example.error.negative.stock.value', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}"
                                    ),
                                    @ExampleObject(
                                            name = "#{messageSource.getMessage('example.error.duplicate.name.name', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}",
                                            value = "#{messageSource.getMessage('example.error.duplicate.name.value', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}"
                                    )
                            }
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "#{messageSource.getMessage('response.404.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "#{messageSource.getMessage('example.error.not.found.name', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}",
                                    value = "#{messageSource.getMessage('example.error.not.found.value', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}"
                            )
                    )
            )
    })
    public ResponseEntity<ProductResponse> update(
            @Parameter(description = "#{messageSource.getMessage('parameter.update.id.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", required = true, example = "1")
            @PathVariable Long id,
            @Parameter(description = "#{messageSource.getMessage('parameter.update.request.description', null, T(org.springframework.context.i18n.LocaleContextHolder).getLocale())}", required = true)
            @Validated @RequestBody UpdateProductRequest request) {
        System.out.println("=== UPDATE REQUEST RECEIVED ===");
        System.out.println("Product ID: " + id);
        System.out.println("Update data: " + request.getName());
        
        UpdateProductCommand command = new UpdateProductCommand(
                id,
                request.getName(),
                request.getDescription(),
                request.getPrice(),
                request.getStock(),
                request.getCategory()
        );
        
        System.out.println("=== EXECUTING UPDATE HANDLER ===");
        ProductResponse response = updateProductHandler.execute(command);
        System.out.println("=== UPDATE RESPONSE CREATED ===");
        
        return ResponseEntity.ok(response);
    }
}
package com.andresmelo.products_service.controller;

import com.andresmelo.products_service.service.ProductService;
import com.andresmelo.products_service.dto.*;
import com.andresmelo.products_service.dto.JsonApiResource.ErrorDetail;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@Tag(name = "Productos", description = "Operaciones CRUD y consulta de productos.")
public class ProductController {

    private final ProductService productService;
    private final ProductMapper productMapper;

    @Operation(
            summary = "Obtener lista paginada de productos",
            description = "Devuelve una colección de recursos de productos en formato JSON:API. Permite paginación con 'page' y 'size'.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Lista de productos paginada.",
                            content = @Content(
                                    mediaType = "application/vnd.api+json",
                                    schema = @Schema(implementation = ProductCollectionResponse.class)
                            )
                    )
            }
    )
    @GetMapping(produces = "application/vnd.api+json")
    public ResponseEntity<JsonApiResource<?>> getAllProducts(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {

        Page<ProductResponseDTO> pageProducts = productService.list(PageRequest.of(page, size));

        int totalPage = pageProducts.getTotalPages();
        JsonApiResource<?> response = productMapper.toCollectionResource(
                pageProducts.getContent(),
                page,
                size,
                pageProducts.getTotalElements(),
                totalPage
        );

        return ResponseEntity.ok().body(response);
    }

    @Operation(
            summary = "Obtener producto por id",
            description = "Devuelve una producto en formato JSON:API. P."
    )
    @GetMapping(value = "/{id}", produces = "application/vnd.api+json")
    public ResponseEntity<JsonApiResource<ProductResponseDTO>> getProductById(@PathVariable Long id) {
        ProductResponseDTO productResponse = productService.findById(id);
        return ResponseEntity.ok(productMapper.toResource(productResponse));
    }

    @Operation(
            summary = "Crear un nuevo producto",
            description = "Requiere la cabecera X-API-KEY. Crea un nuevo recurso y lo devuelve en formato JSON:API con status 201."
    )
    @PostMapping(consumes = "application/vnd.api+json", produces = "application/vnd.api+json")
    public ResponseEntity<JsonApiResource<ProductResponseDTO>> createProduct(
            @Valid @RequestBody ProductRequestWrapper request) {
        ProductRequestDTO productRequest = request.getData().getAttributes();

        ProductResponseDTO productResponse = productService.create(productRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(productMapper.toResource(productResponse));
    }

    @Operation(
            summary = "Actualiza un  producto",
            description = "Requiere la cabecera X-API-KEY. Actualiza un recurso y lo devuelve en formato JSON:API con status 201."
    )
    @PutMapping(value = "/{id}", consumes = "application/vnd.api+json", produces = "application/vnd.api+json")
    public ResponseEntity<JsonApiResource<ProductResponseDTO>> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequestWrapper request) {
        ProductRequestDTO productRequest = request.getData().getAttributes();

        ProductResponseDTO productResponse = productService.update(id, productRequest);
        return ResponseEntity.ok(productMapper.toResource(productResponse));
    }

    @Operation(
            summary = "Elimina un producto",
            description = "Elimina un producto."
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<JsonApiResource> handleValidationExceptions(MethodArgumentNotValidException ex) {
        List<ErrorDetail> errors = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> ErrorDetail.builder()
                        .status("400")
                        .code(error.getField())
                        .title("Error de Validación")
                        .detail(error.getDefaultMessage() != null ? error.getDefaultMessage() : "Campo inválido")
                        .build())
                .collect(Collectors.toList());
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(JsonApiResource.builder().errors(errors).build());
    }
}

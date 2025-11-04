package com.andresmelo.products_service.dto;

import com.andresmelo.products_service.model.ProductCategory;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import jakarta.validation.constraints.*;

import java.util.List;

@Data
public class ProductRequestDTO {

    @NotBlank(message = "El nombre del producto no puede estar vacio.")
    @Schema(description = "Nombre del producto (debe ser obligatorio)")
    private String productName;

    @Schema(description = "Descripcion del producto (Opcional)")
    private String productDescription;

    @NotNull(message = "El precio es obligatorio.")
    @Min(value = 0, message = "El precio del producto debe ser un valor positivo o cero.")
    @Schema(description = "Precio del producto (debe ser positivo o cero).")
    private Double productPrice;

    @NotNull(message = "La categoría es obligatoria.")
    @Schema(description = "Categoria del producto (debe ser positivo o cero).")
    private ProductCategory productCategory;

    @Schema(description = "Imagenes del producto (Opcional).")
    private List<String> productImages;
}

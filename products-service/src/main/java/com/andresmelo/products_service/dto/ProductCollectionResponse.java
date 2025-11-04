package com.andresmelo.products_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import java.util.Map;
import lombok.Data;

@Data
@Schema(description = "Respuesta de Colección Paginada en formato JSON:API.")
public class ProductCollectionResponse {

    @Schema(description = "Colección de recursos de productos.")
    private List<JsonApiResource.DataAttributes<ProductResponseDTO>> data;

    @Schema(description = "Metadatos de paginación (page, size, total, totalPages).")
    private Map<String, Object> meta;

    private List<JsonApiResource.ErrorDetail> errors;
}
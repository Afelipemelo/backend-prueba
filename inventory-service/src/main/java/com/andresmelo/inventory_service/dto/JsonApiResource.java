package com.andresmelo.inventory_service.dto;

import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@Hidden
public class JsonApiResource {

    @NotNull(message = "El miembroData es obligatorio para JSON API")
    @Valid
    @Schema(description = "Requiere el stock y el id del producto (acepta numeros negativos y positivos)")
    private JsonApiData data;
}

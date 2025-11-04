package com.andresmelo.inventory_service.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
public class JsonApiData {

    @NotBlank(message = "El tipo es obligatorio")
    private String type = "inventarios";
    private Long id;

    @Valid
    @NotNull(message = "El miembro attributes es obligatorio")
    private InventoryAttributes attributes;
}

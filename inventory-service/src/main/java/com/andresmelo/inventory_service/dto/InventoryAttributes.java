package com.andresmelo.inventory_service.dto;


import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
public class InventoryAttributes {

    private Integer stock;
    @NotNull(message = "El campo stockChange es obligatorio")
    private Integer stockChange;
}

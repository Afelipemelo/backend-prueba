package com.andresmelo.inventory_service.dto;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class InventoryDto {
    private Long productId;
    private Integer stock;
}

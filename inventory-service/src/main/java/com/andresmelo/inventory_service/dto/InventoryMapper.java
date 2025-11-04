package com.andresmelo.inventory_service.dto;

import com.andresmelo.inventory_service.entity.Inventory;

public class InventoryMapper {
    public static InventoryDto toDto(Inventory entity) {
        InventoryDto dto = new InventoryDto();
        dto.setProductId(entity.getProductId());
        dto.setStock(entity.getStock());
        return dto;
    }

    public static JsonApiResource toJsonApiResource(InventoryDto dto) {

        InventoryAttributes attributes = new InventoryAttributes();
        attributes.setStock(dto.getStock());

        JsonApiData data = new JsonApiData();
        data.setId(dto.getProductId());
        data.setAttributes(attributes);

        JsonApiResource resource = new JsonApiResource();
        resource.setData(data);
        return resource;
    }
}

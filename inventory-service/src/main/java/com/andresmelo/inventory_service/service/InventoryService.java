package com.andresmelo.inventory_service.service;


import com.andresmelo.inventory_service.dto.InventoryDto;

public interface InventoryService {

    InventoryDto getInventory(Long productId);

    InventoryDto updateInventory(Long productId, int quantityChange);
}
package com.andresmelo.inventory_service.service;


import com.andresmelo.inventory_service.dto.InventoryDto;

public interface InventoryService {

    /**
     * Consulta el inventario actual para un producto específico.
     * @param productId  ID del producto.
     * @return  el DTO de Inventario.
     */
    InventoryDto getInventory(Long productId);

    /**
     * Actualiza el inventario sumando o restando una cantidad.
     * @param productId La ID del producto.
     * @param quantityChange Cantidad a sumar (positivo) o restar (negativo).
     * @return el DTO de Inventario actualizado.
     */
    InventoryDto updateInventory(Long productId, int quantityChange);
}
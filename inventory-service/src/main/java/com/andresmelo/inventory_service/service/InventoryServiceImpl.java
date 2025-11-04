package com.andresmelo.inventory_service.service;

import com.andresmelo.inventory_service.dto.*;
import com.andresmelo.inventory_service.entity.Inventory;
import com.andresmelo.inventory_service.exception.InsufficientStockException;
import com.andresmelo.inventory_service.exception.InventoryNotFoundException;
import com.andresmelo.inventory_service.exception.ProductServiceUnavailableException;
import com.andresmelo.inventory_service.repository.InventoryRepository;
import com.andresmelo.inventory_service.service.client.ProductServiceClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Service
public class InventoryServiceImpl implements InventoryService {

    @Autowired
    private final InventoryRepository inventoryRepository;

    private final ProductServiceClient productClient;


    public InventoryServiceImpl(InventoryRepository inventoryRepository, ProductServiceClient productClient) {
        this.inventoryRepository = inventoryRepository;
        this.productClient = productClient;
    }

    @Override
    public InventoryDto getInventory(Long productId) {
        try {
            productClient.getProductById(productId);
        } catch (Exception e) {
            throw new ProductServiceUnavailableException("fallo al conectar con el servicio de productos " + e.getMessage());
        }
        Inventory entity = inventoryRepository.findByProductId(productId)
                .orElseThrow(() -> new InventoryNotFoundException("Inventario del producto con id: " + productId + "no encontrado."));
        return InventoryMapper.toDto(entity);
    }

    @Override
    @Transactional
    public InventoryDto updateInventory(Long productId, int quantityChange) {
        productClient.getProductById(productId);
        Inventory entity = inventoryRepository.findByProductId(productId)
                .orElseThrow(() -> new InventoryNotFoundException("Inventario no encontrado."));
        int oldQuantity = entity.getStock();
        int newQuantity = oldQuantity + quantityChange;

        if (newQuantity < 0) {
            throw new InsufficientStockException("Stock insuficiente. Cantidad actual: " + oldQuantity + ". Cambio solicitado: " + quantityChange);
        }
        entity.setStock(newQuantity);
        inventoryRepository.save(entity);
        emitInventoryEvent(productId, oldQuantity, newQuantity);
        return InventoryMapper.toDto(entity);
    }

    private void emitInventoryEvent(Long productId, int oldQ, int newQ) {
        System.out.println(String.format(
                "[INVENTORY_EVENT] Tipo: QUANTITY_UPDATED, ProductoID: %s, QtyAnterior: %d, QtyNueva: %d, Timestamp: %s",
                productId, oldQ, newQ, Instant.now()
        ));
    }
}

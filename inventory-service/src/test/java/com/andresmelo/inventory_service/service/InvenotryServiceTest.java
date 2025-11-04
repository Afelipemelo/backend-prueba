package com.andresmelo.inventory_service.service;

import com.andresmelo.inventory_service.dto.*;
import com.andresmelo.inventory_service.entity.Inventory;
import com.andresmelo.inventory_service.exception.*;
import com.andresmelo.inventory_service.repository.InventoryRepository;
import com.andresmelo.inventory_service.service.client.ProductServiceClient;
import org.junit.jupiter.api.*;
import org.mockito.*;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class InventoryServiceTest {

    private JsonApiResource createMockProductResponse(Long productId, int currentStock) {
        InventoryAttributes attributes = new InventoryAttributes();
        attributes.setStock(currentStock);
        attributes.setStockChange(0);

        JsonApiData data = new JsonApiData();
        data.setType("inventory");
        data.setId(productId);
        data.setAttributes(attributes);

        JsonApiResource resource = new JsonApiResource();
        resource.setData(data);

        return resource;
    }

    @Mock
    private InventoryRepository inventoryRepository;

    @Mock
    private ProductServiceClient productClient;

    @InjectMocks
    private InventoryServiceImpl inventoryService;

    private Inventory inventoryEntity;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        inventoryEntity = Inventory.builder()
                .id(1L)
                .productId(1L)
                .stock(10)
                .build();
    }

    @Test
    @DisplayName("Debe devolver el inventario cuando el producto y el registro existen")
    void getInventory_ShouldReturnDto_WhenExists() {
        JsonApiResource mockResponse = createMockProductResponse(1L, 85);

        when(productClient.getProductById(1L)).thenReturn(mockResponse);

        when(inventoryRepository.findByProductId(1L)).thenReturn(Optional.of(inventoryEntity));

        InventoryDto result = inventoryService.getInventory(1L);

        assertNotNull(result);
        assertEquals(1L, result.getProductId());
        assertEquals(10, result.getStock());
        verify(inventoryRepository, times(1)).findByProductId(1L);
    }

    @Test
    @DisplayName("Debe lanzar InventoryNotFoundException cuando el inventario no exista")
    void getInventory_ShouldThrowException_WhenInventoryNotFound() {
        JsonApiResource mockResponse = createMockProductResponse(1L, 85);
        when(productClient.getProductById(1L)).thenReturn(mockResponse);
        when(inventoryRepository.findByProductId(1L)).thenReturn(Optional.empty());

        assertThrows(InventoryNotFoundException.class, () -> inventoryService.getInventory(1L));
    }

    @Test
    @DisplayName("Debe lanzar ProductServiceUnavailableException cuando el servicio de productos falle")
    void getInventory_ShouldThrowException_WhenProductServiceFails() {
        when(productClient.getProductById(1L)).thenThrow(new RuntimeException("Timeout"));

        assertThrows(ProductServiceUnavailableException.class, () -> inventoryService.getInventory(1L));
    }

    @Test
    @DisplayName("Debe actualizar y guardar el inventario cuando el cambio es válido")
    void updateInventory_ShouldUpdate_WhenValidChange() {
        JsonApiResource mockResponse = createMockProductResponse(1L, 85);

        when(productClient.getProductById(1L)).thenReturn(mockResponse);
        when(inventoryRepository.findByProductId(1L)).thenReturn(Optional.of(inventoryEntity));
        when(inventoryRepository.save(any(Inventory.class))).thenReturn(inventoryEntity);

        InventoryDto result = inventoryService.updateInventory(1L, 5);

        assertEquals(15, result.getStock());
        verify(inventoryRepository, times(1)).save(any(Inventory.class));
    }

    @Test
    @DisplayName("Debe lanzar InsufficientStockException cuando el stock resultante es negativo")
    void updateInventory_ShouldThrowException_WhenStockNegative() {
        JsonApiResource mockResponse = createMockProductResponse(1L, 85);

        when(productClient.getProductById(1L)).thenReturn(mockResponse);
        when(inventoryRepository.findByProductId(1L)).thenReturn(Optional.of(inventoryEntity));

        assertThrows(InsufficientStockException.class, () -> inventoryService.updateInventory(1L, -20));
    }

    @Test
    @DisplayName("Debe lanzar InventoryNotFoundException cuando el inventario no exista al actualizar")
    void updateInventory_ShouldThrowException_WhenInventoryNotFound() {
        JsonApiResource mockResponse = createMockProductResponse(1L, 85);

        when(productClient.getProductById(1L)).thenReturn(mockResponse);
        when(inventoryRepository.findByProductId(1L)).thenReturn(Optional.empty());

        assertThrows(InventoryNotFoundException.class, () -> inventoryService.updateInventory(1L, 5));
    }
}
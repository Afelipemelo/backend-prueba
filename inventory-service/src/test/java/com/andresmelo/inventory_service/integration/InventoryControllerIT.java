package com.andresmelo.inventory_service.integration;

import com.andresmelo.inventory_service.dto.InventoryDto;
import com.andresmelo.inventory_service.exception.*;
import com.andresmelo.inventory_service.service.InventoryService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class InventoryControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private InventoryService inventoryService;

    private final String BASE_URL = "/api/v1/inventories";
    private final String JSON_API_MEDIA_TYPE = "application/vnd.api+json";

    private InventoryDto sampleDto;

    @BeforeEach
    void setUp() {
        sampleDto = InventoryDto.builder()
                .productId(1L)
                .stock(15)
                .build();
    }

    @Test
    @DisplayName("Debe retornar 200 y el inventario cuando el producto existe")
    void getInventory_ShouldReturn200_WhenExists() throws Exception {
        when(inventoryService.getInventory(1L)).thenReturn(sampleDto);

        mockMvc.perform(get(BASE_URL + "/1")
                        .accept(JSON_API_MEDIA_TYPE))
                .andExpect(status().isOk())
                .andExpect(content().contentType(JSON_API_MEDIA_TYPE))
                .andExpect(jsonPath("$.data.attributes.stock").value(15));
    }

    @Test
    @DisplayName("Debe retornar 404 cuando el inventario no exista")
    void getInventory_ShouldReturn404_WhenNotFound() throws Exception {
        when(inventoryService.getInventory(anyLong()))
                .thenThrow(new InventoryNotFoundException("Inventario no encontrado"));

        mockMvc.perform(get(BASE_URL + "/999")
                        .accept(JSON_API_MEDIA_TYPE))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Debe retornar 200 y actualizar el stock correctamente")
    void updateInventory_ShouldReturn200_WhenValidRequest() throws Exception {
        InventoryDto updatedDto = InventoryDto.builder()
                .productId(1L)
                .stock(20)
                .build();

        when(inventoryService.updateInventory(1L, 5)).thenReturn(updatedDto);

        String validJson = """
                {
                  "data": {
                    "attributes": {
                      "stockChange": 5
                    }
                  }
                }
                """;

        mockMvc.perform(patch(BASE_URL + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(JSON_API_MEDIA_TYPE)
                        .content(validJson))
                .andExpect(status().isOk())
                .andExpect(content().contentType(JSON_API_MEDIA_TYPE))
                .andExpect(jsonPath("$.data.attributes.stock").value(20));
    }

    @Test
    @DisplayName("Debe retornar 400 si falta el campo stockChange en la solicitud")
    void updateInventory_ShouldReturn400_WhenMissingStockChange() throws Exception {
        String invalidJson = """
                {
                  "data": {
                    "attributes": {}
                  }
                }
                """;

        mockMvc.perform(patch(BASE_URL + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(JSON_API_MEDIA_TYPE)
                        .content(invalidJson))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Debe retornar 409 si la operación causa stock negativo")
    void updateInventory_ShouldReturn409_WhenInsufficientStock() throws Exception {
        when(inventoryService.updateInventory(anyLong(), anyInt()))
                .thenThrow(new InsufficientStockException("Stock insuficiente"));

        String json = """
                {
                  "data": {
                    "attributes": {
                      "stockChange": -99
                    }
                  }
                }
                """;

        mockMvc.perform(patch(BASE_URL + "/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(JSON_API_MEDIA_TYPE)
                        .content(json))
                .andExpect(status().isBadRequest());
    }
}

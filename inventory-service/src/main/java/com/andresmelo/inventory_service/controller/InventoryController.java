package com.andresmelo.inventory_service.controller;

import com.andresmelo.inventory_service.dto.*;
import com.andresmelo.inventory_service.service.InventoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/inventories")
public class InventoryController {

    private final InventoryService inventoryService;

    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @Operation(
            summary = "Obtener producto por id",
            description = "Devuelve la existencia de un producto"
    )
    @GetMapping(value = "/{productId}", produces = "application/vnd.api+json")
    @ResponseStatus(HttpStatus.OK)
    public JsonApiResource getInventory(@PathVariable Long productId) {
        InventoryDto inventoryDto = inventoryService.getInventory(productId);
        return InventoryMapper.toJsonApiResource(inventoryDto);
    }

    @Operation(
            summary = "Actualiza un stock",
            description = "Actualiza el stock de un producto con el ID especificado.",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Contiene la cantidad a sumar o restar (stockChange) en el atributo 'data.attributes'.",
                    required = true,
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = JsonApiResource.class),
                            examples = @ExampleObject(
                                    name = "Stock Update Example",
                                    value = "{\"data\": {\"type\": \"inventarios\", \"attributes\": {\"stockChange\": 10}}}"
                            )
                    )
            ),
            responses = {@ApiResponse(responseCode = "200", description = "Stock actualizado exitosamente", content = @Content(schema = @Schema(implementation = JsonApiResource.class))),
                    @ApiResponse(responseCode = "400", description = "Solicitud inválida o 'quantity_change' faltante"),
                    @ApiResponse(responseCode = "404", description = "Producto no encontrado")
            }
    )
    @PatchMapping(value = "/{productId}",
            consumes = "application/json",
            produces = "application/vnd.api+json")
    @ResponseStatus(HttpStatus.OK)
    public JsonApiResource updateInventory(@PathVariable Long productId,
                                           @Valid @RequestBody JsonApiResource request) {
        Integer quantityChange = request.getData().getAttributes().getStockChange();
        if (quantityChange == null) {
            throw new IllegalArgumentException("El campo quantity_change es requerido en la solicitud.");
        }
        InventoryDto updatedDto = inventoryService.updateInventory(productId, quantityChange);

        return InventoryMapper.toJsonApiResource(updatedDto);
    }
}
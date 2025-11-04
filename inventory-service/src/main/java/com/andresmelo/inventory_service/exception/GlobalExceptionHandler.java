package com.andresmelo.inventory_service.exception;

import com.andresmelo.inventory_service.dto.error.JsonApiErrorResponse;
import com.andresmelo.inventory_service.dto.error.JsonApiErrorMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler({InsufficientStockException.class, IllegalArgumentException.class})
    public ResponseEntity<JsonApiErrorResponse> handleBadRequest(RuntimeException ex) {
        JsonApiErrorResponse error = JsonApiErrorMapper.fromException(ex, "400", HttpStatus.BAD_REQUEST);
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler({InventoryNotFoundException.class, ProductNotFoundException.class})
    public ResponseEntity<JsonApiErrorResponse> handleNotFound(RuntimeException ex) {
        JsonApiErrorResponse error = JsonApiErrorMapper.fromException(ex, "404", HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ProductServiceUnavailableException.class)
    public ResponseEntity<JsonApiErrorResponse> handleServiceUnavailable(ProductServiceUnavailableException ex) {
        JsonApiErrorResponse error = JsonApiErrorMapper.fromException(ex, "503", HttpStatus.SERVICE_UNAVAILABLE);
        return new ResponseEntity<>(error, HttpStatus.SERVICE_UNAVAILABLE);
    }
}
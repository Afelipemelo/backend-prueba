package com.andresmelo.products_service.exception;

import com.andresmelo.products_service.dto.JsonApiResource;
import com.andresmelo.products_service.dto.JsonApiResource.ErrorDetail;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<JsonApiResource<?>> handleValidationExceptions(MethodArgumentNotValidException exception) {
        List<ErrorDetail> errors = exception.getBindingResult().getFieldErrors().stream()
                .map(fieldError -> ErrorDetail.builder()
                        .status(String.valueOf(HttpStatus.BAD_REQUEST.value()))
                        .title("Error de Validación del Campo")
                        .detail(fieldError.getDefaultMessage())
                        .code(fieldError.getField())
                        .build())
                .toList();

        JsonApiResource<?> errorBody = JsonApiResource.builder()
                .errors(errors)
                .build();

        return new ResponseEntity<>(errorBody, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ProductAlreadyExistsException.class)
    public ResponseEntity<JsonApiResource<?>> handleConflictException(ProductAlreadyExistsException exception) {
        ErrorDetail error = ErrorDetail.builder()
                .status(String.valueOf(HttpStatus.CONFLICT.value()))
                .title("Conflicto de Recurso")
                .detail(exception.getMessage())
                .code("PRODUCT_ALREADY_EXISTS")
                .build();
        JsonApiResource<?> errorBody = JsonApiResource.builder()
                .errors(List.of(error))
                .build();
        return new ResponseEntity<>(errorBody, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<JsonApiResource<?>> handleNotFoundException(ProductNotFoundException exception) {
        ErrorDetail error = ErrorDetail.builder()
                .status(String.valueOf(HttpStatus.NOT_FOUND.value()))
                .title("Recurso No Encontrado")
                .detail(exception.getMessage())
                .code("PRODUCT_NOT_FOUND")
                .build();

        JsonApiResource<?> errorBody = JsonApiResource.builder()
                .errors(List.of(error))
                .build();

        return new ResponseEntity<>(errorBody, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<JsonApiResource<?>> handleGenericRuntimeException(Exception exception) {

        ErrorDetail error = ErrorDetail.builder()
                .status(String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()))
                .title("Error Interno del Servidor")
                .detail("Ocurrió un error inesperado. Contacte al administrador.")
                .code("INTERNAL_ERROR")
                .build();

        JsonApiResource<?> errorBody = JsonApiResource.builder()
                .errors(List.of(error))
                .build();

        return new ResponseEntity<>(errorBody, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

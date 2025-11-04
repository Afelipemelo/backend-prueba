package com.andresmelo.inventory_service.dto.error;

import org.springframework.http.HttpStatus;

import java.util.Collections;


public class JsonApiErrorMapper {

    public static JsonApiErrorResponse fromException(RuntimeException ex, String statusCode, HttpStatus httpStatus) {

        String title = httpStatus.getReasonPhrase() != null ? httpStatus.getReasonPhrase() : httpStatus.name();

        String detail = ex.getMessage() != null ? ex.getMessage() : "Ocurrió un error inesperado.";

        JsonApiError error = new JsonApiError(statusCode, title, detail);

        return new JsonApiErrorResponse(Collections.singletonList(error));
    }
}
package com.andresmelo.inventory_service.dto.error;

import lombok.*;

import java.util.List;

@Getter
@AllArgsConstructor
public class JsonApiErrorResponse {

    private final List<JsonApiError> errors;

}
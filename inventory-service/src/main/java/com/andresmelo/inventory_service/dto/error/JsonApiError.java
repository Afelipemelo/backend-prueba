package com.andresmelo.inventory_service.dto.error;

import lombok.*;

@Getter
@AllArgsConstructor
public class JsonApiError {
    private final String status;
    private final String title;
    private final String detail;
}
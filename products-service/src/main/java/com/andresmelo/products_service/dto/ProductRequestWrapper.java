package com.andresmelo.products_service.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.Valid;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductRequestWrapper {

    @Valid
    private DataAttributes data;

    @Data
    public static class DataAttributes {
        private String type;
        @Valid
        private ProductRequestDTO attributes;
    }
}
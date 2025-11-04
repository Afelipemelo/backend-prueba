package com.andresmelo.products_service.model;

public enum ProductCategory {
    HEALTH_BEAUTY,
    FASHION_ACCESSORIES,
    ELECTRONICS_TECHNOLOGY,
    HOME_DECORATION,
    TOYS_BAY,
    SPORTS;

    public String getDisplayName() {
        return this.name().toLowerCase().replace('_', ' ');
    }
}
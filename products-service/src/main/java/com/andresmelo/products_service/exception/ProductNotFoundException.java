package com.andresmelo.products_service.exception;

public class ProductNotFoundException extends RuntimeException {

    public ProductNotFoundException(Long id) {
        super("No se encontro el producto con ID : " + id);
    }
}

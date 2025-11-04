package com.andresmelo.products_service.exception;

public class ProductAlreadyExistsException extends RuntimeException {
    public ProductAlreadyExistsException(String name) {
        super("El producto con el nombre " + name + " ya existe.");
    }
}

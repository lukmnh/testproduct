package com.example.demo.exception;

public class ProductUpdateException extends RuntimeException{
    public ProductUpdateException(long id) {
        super("Failed to update product with id " + id);
    }
}

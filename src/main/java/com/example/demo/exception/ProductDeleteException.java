package com.example.demo.exception;

public class ProductDeleteException extends RuntimeException{
    public ProductDeleteException(long id){
        super("Failed to delete product with id " + id);
    }
}

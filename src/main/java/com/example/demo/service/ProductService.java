package com.example.demo.service;

import com.example.demo.dto.CreateProductRequest;
import com.example.demo.dto.ProductResponse;

import java.util.List;

public interface ProductService {
    ProductResponse createUser(CreateProductRequest data);
    ProductResponse findById(Long id);
    List<ProductResponse> findAll();
    void updateUser(long id, CreateProductRequest data);
    void deleteUser(long id);
}

package com.example.demo.service;

import com.example.demo.dto.CreateProductRequest;
import com.example.demo.dto.ProductResponse;
import jakarta.validation.Valid;

import java.util.List;

public interface ProductService {
    ProductResponse createUser(CreateProductRequest data);
    ProductResponse findById(Long id);
    List<ProductResponse> findAll();
}

package com.example.demo.service.Impl;

import com.example.demo.entity.Product;
import com.example.demo.exception.DuplicateProductNameException;
import com.example.demo.exception.ProductDeleteException;
import com.example.demo.exception.ProductNotFoundException;
import com.example.demo.exception.ProductUpdateException;
import com.example.demo.repository.ProductRepository;
import com.example.demo.dto.CreateProductRequest;
import com.example.demo.dto.ProductResponse;
import com.example.demo.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public ProductResponse createUser(CreateProductRequest data) {
        if(productRepository.existsByName(data.getName())){
            throw new DuplicateProductNameException(data.getName());
        }

        Product product = Product.builder()
                .name(data.getName())
                .price(data.getPrice())
                .build();

        Product savedProduct = productRepository.save(product);

        return ProductResponse.builder()
                .id(savedProduct.getId())
                .name(savedProduct.getName())
                .price(savedProduct.getPrice())
                .build();
    }

    @Override
    public ProductResponse findById(Long id) {
        Product product = productRepository.findById(id)
                        .orElseThrow(
                                () -> new ProductNotFoundException(id)
                        );

        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .price(product.getPrice())
                .build();
    }

    @Override
    public List<ProductResponse> findAll() {
        return productRepository.findAll()
                .stream()
                .map(product ->
                        ProductResponse.builder()
                                .id(product.getId())
                                .name(product.getName())
                                .price(product.getPrice())
                                .build())
                .toList();
    }

    @Override
    public void updateUser(long id, CreateProductRequest data) {
       productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
       boolean isUpdated = productRepository.update(id, data);
        if (!isUpdated) {
            throw new ProductUpdateException(id);
        }
    }

    @Override
    public void deleteUser(long id) {
        productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
        boolean isDeleted = productRepository.delete(id);
        if(!isDeleted){
            throw new ProductDeleteException(id);
        }
    }
}

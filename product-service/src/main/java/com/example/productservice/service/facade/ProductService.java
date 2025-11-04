package com.example.productservice.service.facade;

import com.example.productservice.domain.Product;

import java.util.List;

public interface ProductService {
    Product create(Product product);
    Product getById(Long productId);
    List<Product> getAll();
    Product update(Long productId, Product product);
    void delete(Long productId);
}
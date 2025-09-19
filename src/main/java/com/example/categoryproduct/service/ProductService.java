package com.example.categoryproduct.service;

import java.util.List;
import java.util.Optional;

import com.example.categoryproduct.entity.Product;

public interface ProductService {
    List<Product> getAll();
    Product create(Product product);
    Optional<Product> getById(Integer id);
    Product update(Integer id, Product product);
    boolean changeStatus(Integer id);
    void delete(Integer id);
}

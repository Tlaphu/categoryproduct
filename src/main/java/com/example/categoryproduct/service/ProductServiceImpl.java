package com.example.categoryproduct.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.categoryproduct.entity.Product;
import com.example.categoryproduct.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository repo;

    public ProductServiceImpl(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Product> getAll() {
        return repo.findAll();
    }

    @Override
    public Product create(Product product) {
        product.setId(null); // auto increment
        return repo.save(product);
    }

    @Override
    public Optional<Product> getById(Integer id) {
        return repo.findById(id);
    }

    @Override
    public Product update(Integer id, Product product) {
        return repo.findById(id).map(existing -> {
            existing.setName(product.getName());
            existing.setPrice(product.getPrice());
            existing.setStock(product.getStock());
            existing.setStatus(product.isStatus());
            existing.setCategory(product.getCategory()); // cập nhật category
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Product not found: " + id));
    }

    @Override
    public boolean changeStatus(Integer id) {
        return repo.findById(id).map(p -> {
            p.setStatus(!p.isStatus());
            repo.save(p);
            return p.isStatus();
        }).orElseThrow(() -> new RuntimeException("Product not found: " + id));
    }

    @Override
    public void delete(Integer id) {
        repo.deleteById(id);
    }
}

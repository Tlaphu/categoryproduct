package com.example.categoryproduct.service;

import java.util.List;
import java.util.Optional;

import com.example.categoryproduct.entity.Category;

public interface CategoryService {
    List<Category> getAll();
    Category create(Category category);
    Optional<Category> getById(Integer id);
    Category update(Integer id, Category category);
    boolean changeStatus(Integer id);
    void delete(Integer id);
}

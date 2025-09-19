package com.example.categoryproduct.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.categoryproduct.entity.Category;
import com.example.categoryproduct.repository.CategoryRepository;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repo;

    public CategoryServiceImpl(CategoryRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Category> getAll() {
        return repo.findAll();
    }

    @Override
    public Category create(Category category) {
        category.setId(null); // đảm bảo tạo mới
        return repo.save(category);
    }

    @Override
    public Optional<Category> getById(Integer id) {
        return repo.findById(id);
    }

    @Override
    public Category update(Integer id, Category category) {
        return repo.findById(id).map(existing -> {
            existing.setName(category.getName());
            existing.setStatus(category.isStatus());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Category not found: " + id));
    }

    @Override
    public boolean changeStatus(Integer id) {
        return repo.findById(id).map(c -> {
            c.setStatus(!c.isStatus()); // đảo trạng thái
            repo.save(c);
            return c.isStatus();
        }).orElseThrow(() -> new RuntimeException("Category not found: " + id));
    }

    @Override
    public void delete(Integer id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Category not found: " + id);
        }
        repo.deleteById(id);
    }
}

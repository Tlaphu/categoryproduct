package com.example.categoryproduct.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.categoryproduct.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
}

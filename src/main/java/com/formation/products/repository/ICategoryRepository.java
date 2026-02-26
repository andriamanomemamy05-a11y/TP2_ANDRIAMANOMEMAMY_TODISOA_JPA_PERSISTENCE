package com.formation.products.repository;

import com.formation.products.model.Category;
import java.util.List;
import java.util.Optional;

public interface ICategoryRepository {
    Category save(Category category);
    Optional<Category> findById(Long id);
    List<Category> findAll();
    void delete(Long id);
    Optional<Category> findByName(String name);
}
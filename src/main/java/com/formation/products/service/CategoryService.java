package com.formation.products.service;

import com.formation.products.model.Category;
import com.formation.products.repository.ICategoryRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
@Transactional
public class CategoryService {

    @Inject
    private ICategoryRepository categoryRepository;

    public Category createCategory(String name, String description) {
        Category category = new Category(name);
        category.setDescription(description);
        categoryRepository.save(category);
        return category;
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public Category getCategoryWithProducts(Long id) {
        // Utilise JOIN FETCH pour récupérer les products
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        category.getProducts().size(); // Force le chargement si LAZY
        return category;
    }

    public void deleteCategory(Long id) {
        categoryRepository.delete(id);
        // Tous les products associés seront supprimés si orphanRemoval=true
    }
}
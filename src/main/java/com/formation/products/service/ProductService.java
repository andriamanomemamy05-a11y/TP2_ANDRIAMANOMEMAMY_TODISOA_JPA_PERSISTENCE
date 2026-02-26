package com.formation.products.service;

import com.formation.products.model.Category;
import com.formation.products.model.Product;
import com.formation.products.repository.ICategoryRepository;
import com.formation.products.repository.IProductRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
@Transactional  // Toute la classe est transactionnelle
public class ProductService {

    @Inject
    private IProductRepository productRepository;

    @Inject
    private ICategoryRepository categoryRepository;

    // 🔹 Créer un product et assigner une category (création si inexistante)
    public Product createProductWithCategory(Product product, String categoryName) {
        // 1️⃣ Chercher la category
        Optional<Category> categoryOpt = categoryRepository.findByName(categoryName);
        Category category;
        if (categoryOpt.isPresent()) {
            category = categoryOpt.get();
        } else {
            category = new Category(categoryName);
            categoryRepository.save(category);
        }

        // 2️⃣ Assigner au product
        product.setCategory(category);

        // 3️⃣ Sauvegarder
        productRepository.save(product);

        return product;
    }

    // 🔹 Modifier le stock d'un product
    public void updateStock(Long productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setStock(quantity);
        // Pas besoin d'appeler save() si product est déjà managed
    }

    // 🔹 Transférer tous les products d'une category vers une autre
    public void transferProducts(Long fromCategoryId, Long toCategoryId) {
        Category fromCategory = categoryRepository.findById(fromCategoryId)
                .orElseThrow(() -> new RuntimeException("From Category not found"));
        Category toCategory = categoryRepository.findById(toCategoryId)
                .orElseThrow(() -> new RuntimeException("To Category not found"));

        List<Product> productsToTransfer = productRepository.findByCategory(fromCategory);
        for (Product p : productsToTransfer) {
            p.setCategory(toCategory);
            // Modification automatique dans la transaction
        }
    }

    // Pas de JOIN FETCH
    public List<Product> findAllSlow() {
        return productRepository.findAllSlow();
    }

    // AVEC
    public List<Product> findAllOptimized() {
    return productRepository.findAll();
}
}
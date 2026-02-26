package com.formation.products.repository;

import com.formation.products.model.Product;
import com.formation.products.dto.CategoryStats;
import com.formation.products.model.Category;
import com.formation.products.model.Supplier;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface IProductRepository {

    Product save(Product product);

    Optional<Product> findById(Long id);

    List<Product> findAll();

    List<Product> findByCategory(Category category);

    List<Product> findBySupplier(Supplier supplier);

    List<Product> findByPriceRange(BigDecimal min, BigDecimal max);

    List<Product> searchByName(String keyword);

    void delete(Long id);

    long count();

    List<Object[]> countByCategory();
    List<Object[]> averagePriceByCategory();
    List<Product> findTopExpensive(int limit);
    List<Product> findNeverOrderedProducts();
    List<Category> findCategoriesWithMinProducts(int minProducts);

    // Requête JPQL avec DTO : Signature de la méthode
    List<CategoryStats> getCategoryStats();

    List<Product> findAllSlow();
}
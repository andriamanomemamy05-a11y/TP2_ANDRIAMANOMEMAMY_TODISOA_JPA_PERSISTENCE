package com.formation.products.api;

import com.formation.products.model.Category;
import com.formation.products.model.Product;
import com.formation.products.repository.ICategoryRepository;
import com.formation.products.repository.IProductRepository;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.math.BigDecimal;

@Path("/test-repositories")
@Produces(MediaType.TEXT_PLAIN)
public class TestRepositoryResource {

    @Inject
    private IProductRepository productRepository;

    @Inject
    private ICategoryRepository categoryRepository;

    @GET
    @Transactional
    public String testRepositories() {

        // 1️⃣ Créer une catégorie
        Category cat = new Category();
        cat.setName("Informatique");
        categoryRepository.save(cat);

        // 2️⃣ Créer un produit
        Product p = new Product();
        p.setName("Laptop HP");
        p.setPrice(new BigDecimal("1200"));
        p.setCategory(cat);

        productRepository.save(p);

        // 3️⃣ Find by ID
        productRepository.findById(p.getId());

        // 4️⃣ Update
        p.setPrice(new BigDecimal("1350"));
        productRepository.save(p);

        // 5️⃣ Count
        productRepository.count();

        // 6️⃣ Find all (JOIN FETCH)
        productRepository.findAll();

        // 7️⃣ Delete
        productRepository.delete(p.getId());

        return "TEST OK – check Hibernate logs";
    }
}
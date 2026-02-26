package com.formation.products.api;

import com.formation.products.model.*;
import com.formation.products.repository.IProductRepository;
import com.formation.products.repository.ICategoryRepository;
import com.formation.products.repository.ISupplierRepository;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/test-entities")
public class TestEntityResource {

    @Inject
    private IProductRepository productRepository;

    @Inject
    private ICategoryRepository categoryRepository;

    @Inject
    private ISupplierRepository supplierRepository;

    @GET
    @Transactional
    public String testEntities() {
        Category cat = new Category();
        cat.setName("Catégorie Test");
        categoryRepository.save(cat);

        Supplier sup = new Supplier();
        sup.setName("Supplier Test");
        sup.setEmail("supplier@test.com");
        supplierRepository.save(sup);

        Product prod = new Product();
        prod.setName("Produit Test");
        prod.setPrice(new java.math.BigDecimal("10.50"));
        prod.setStock(5);
        prod.setCategory(cat);
        prod.setSupplier(sup);
        productRepository.save(prod);

        return "Entities created. IDs: Cat=" + cat.getId() +
               ", Sup=" + sup.getId() + ", Prod=" + prod.getId();
    }
}
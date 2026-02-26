package com.formation.products.api;

import com.formation.products.model.Product;
import com.formation.products.repository.IProductRepository;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/test-transactions")
public class TestTransactionResource {

    @Inject
    private IProductRepository productRepository;

    @GET
    @Path("/rollback")
    @Transactional
    public String testRollback() {
        Product p = new Product();
        p.setName("Rollback Test");
        p.setPrice(new java.math.BigDecimal("50"));
        p.setStock(10);

        productRepository.save(p);

        // Lever une exception volontaire pour rollback
        throw new RuntimeException("Test rollback");

        // Cette ligne n'est jamais atteinte
        // return "Ce produit ne sera jamais persisté";
    }
}
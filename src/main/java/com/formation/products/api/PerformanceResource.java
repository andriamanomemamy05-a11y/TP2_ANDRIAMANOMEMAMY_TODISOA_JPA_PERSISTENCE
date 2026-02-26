package com.formation.products.api;

import com.formation.products.model.Product;
import com.formation.products.service.ProductService;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/performance")
@Produces(MediaType.APPLICATION_JSON)
public class PerformanceResource {

    @Inject
    private ProductService productService;

    // Endpoint lent (N+1)
    @GET
    @Path("/products/slow")
    public List<Product> getProductsSlow() {
        return productService.findAllSlow();  // Méthode sans JOIN FETCH
    }

    // Endpoint optimisé
    @GET
    @Path("/products/fast")
    public List<Product> getProductsFast() {
        return productService.findAllOptimized();  // Méthode avec JOIN FETCH
    }
}   
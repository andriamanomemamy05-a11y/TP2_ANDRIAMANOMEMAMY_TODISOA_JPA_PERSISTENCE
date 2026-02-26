package com.formation.products.api;

import com.formation.products.dto.CategoryStats;
import com.formation.products.repository.IProductRepository;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;

// appeler le repository -> appeler le repository
@Path("/stats")
@Produces(MediaType.APPLICATION_JSON)
public class StatsResource {

    @Inject
    private IProductRepository productRepository;

    @GET
    @Path("/categories")
    public List<CategoryStats> getCategoryStats() {
        return productRepository.getCategoryStats();
    }
}
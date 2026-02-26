package com.formation.products.api;

import com.formation.products.model.Category;
import com.formation.products.model.Product;
import com.formation.products.model.Supplier;
import com.formation.products.repository.IProductRepository;
import com.formation.products.repository.ICategoryRepository;
import com.formation.products.repository.ISupplierRepository;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.math.BigDecimal;

@Path("/test")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TestController {

    @Inject
    private ICategoryRepository categoryRepo;

    @Inject
    private ISupplierRepository supplierRepo;

    @Inject
    private IProductRepository productRepo;

    // Crée une catégorie, un fournisseur et un produit lié aux deux
    @POST
    @Path("/create")
    public Response createEntities() {

        // 1️⃣ Category
        Category cat = new Category("Électronique");
        cat.setDescription("Produits électroniques divers");
        categoryRepo.save(cat);

        // 2️⃣ Supplier
        Supplier sup = new Supplier("Tech Supplier");
        sup.setEmail("contact@techsupplier.com");
        sup.setPhone("+33123456789");
        supplierRepo.save(sup);

        // 3️⃣ Product
        Product prod = new Product();
        prod.setName("Smartphone X");
        prod.setDescription("Smartphone dernier modèle");
        prod.setPrice(new BigDecimal("799.99"));
        prod.setStock(50);
        prod.setCategory(cat);
        prod.setSupplier(sup);
        productRepo.save(prod);

        return Response.ok(
            "Création réussie : Category ID = " + cat.getId() +
            ", Supplier ID = " + sup.getId() +
            ", Product ID = " + prod.getId()
        ).build();
    }

    // Vérifier les produits en base
    @GET
    @Path("/products")
    public Response listProducts() {
        return Response.ok(productRepo.findAll()).build();
    }
}
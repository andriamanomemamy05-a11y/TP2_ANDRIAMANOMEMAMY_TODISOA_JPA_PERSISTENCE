package com.formation.products.api;

import com.formation.products.model.*;
import com.formation.products.service.OrderService;
import com.formation.products.repository.IProductRepository;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Path("/test-orders")
@Produces(MediaType.APPLICATION_JSON)
public class TestOrderResource {

    @Inject
    private IProductRepository productRepository;

    @Inject
    private OrderService orderService;

    @GET
    @Path("/full-scenario")
    @Transactional
    public String testFullOrderScenario() {

        // 1️⃣ Créer 3 produits
        Product p1 = new Product();
        p1.setName("Produit A");
        p1.setDescription("Description A");
        p1.setPrice(new BigDecimal("10"));
        p1.setStock(100);

        Product p2 = new Product();
        p2.setName("Produit B");
        p2.setDescription("Description B");
        p2.setPrice(new BigDecimal("20"));
        p2.setStock(50);

        Product p3 = new Product();
        p3.setName("Produit C");
        p3.setDescription("Description C");
        p3.setPrice(new BigDecimal("30"));
        p3.setStock(30);

        productRepository.save(p1);
        productRepository.save(p2);
        productRepository.save(p3);

        // 2️⃣ Créer une commande avec ces 3 produits
        Map<Long, Integer> items = new HashMap<>();
        items.put(p1.getId(), 2);
        items.put(p2.getId(), 1);
        items.put(p3.getId(), 3);

        Order order = orderService.createOrder("Alice", "alice@email.com", items);

        // Vérifications intermédiaires
        StringBuilder result = new StringBuilder();
        result.append("Order ID: ").append(order.getId()).append("\n");
        result.append("Total Items: ").append(order.getItems().size()).append("\n");
        result.append("Total Amount: ").append(order.getTotalAmount()).append("\n");

        // 3️⃣ Modifier la quantité d'un item et recalculer
        OrderItem firstItem = order.getItems().get(0);
        firstItem.setQuantity(5);
        order.calculateTotal();

        result.append("Après modification quantité premier item:\n");
        result.append("Total Amount: ").append(order.getTotalAmount()).append("\n");

        // 4️⃣ Supprimer un item → orphanRemoval
        OrderItem toRemove = order.getItems().get(1);
        order.removeItem(toRemove);
        order.calculateTotal();

        result.append("Après suppression d'un item:\n");
        result.append("Total Items: ").append(order.getItems().size()).append("\n");
        result.append("Total Amount: ").append(order.getTotalAmount()).append("\n");

        // 5️⃣ Supprimer la commande → cascade sur les OrderItems
        orderService.deleteOrder(order.getId());

        result.append("Order supprimée. Vérifiez la base: OrderItems aussi supprimés.");

        return result.toString();
    }
}
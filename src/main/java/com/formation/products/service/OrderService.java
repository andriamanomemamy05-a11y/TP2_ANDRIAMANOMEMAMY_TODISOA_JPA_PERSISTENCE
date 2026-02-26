package com.formation.products.service;

import com.formation.products.model.*;
import com.formation.products.repository.IOrderRepository;
import com.formation.products.repository.IProductRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.Map;

@ApplicationScoped
@Transactional
public class OrderService {

    @Inject
    private IOrderRepository orderRepository;

    @Inject
    private IProductRepository productRepository;

    public Order createOrder(String customerName, String customerEmail, Map<Long, Integer> productsAndQuantities) {
        Order order = new Order();
        order.setCustomerName(customerName);
        order.setCustomerEmail(customerEmail);

        for (Map.Entry<Long, Integer> entry : productsAndQuantities.entrySet()) {
            Long productId = entry.getKey();
            int quantity = entry.getValue();

            Product product = productRepository.findById(productId).orElseThrow();
            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantity(quantity);
            item.setUnitPrice(product.getPrice());

            order.addItem(item);
        }

        order.calculateTotal();
        return orderRepository.save(order);
    }

    public void updateOrderStatus(Long orderId, OrderStatus newStatus) {
        Order order = orderRepository.findById(orderId).orElseThrow();
        order.setStatus(newStatus);
    }

    @Transactional
    public void deleteOrder(Long orderId) {
        // Charger la commande
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // Supprimer la commande (cascade supprimera automatiquement les OrderItems)
        orderRepository.delete(orderId);
    }
}
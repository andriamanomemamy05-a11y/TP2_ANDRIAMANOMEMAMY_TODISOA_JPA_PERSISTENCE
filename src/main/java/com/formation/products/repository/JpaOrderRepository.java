package com.formation.products.repository;

import com.formation.products.model.Order;
import com.formation.products.model.OrderStatus;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class JpaOrderRepository implements IOrderRepository {

    @PersistenceContext(unitName = "productsPU")
    private EntityManager em;

    @Override
    public Order save(Order order) {
        if (order.getId() == null) {
            em.persist(order);
            return order;
        } else {
            return em.merge(order);
        }
    }

    @Override
    public Optional<Order> findById(Long id) {
        return Optional.ofNullable(em.find(Order.class, id));
    }

    @Override
    public List<Order> findAll() {
        TypedQuery<Order> query = em.createQuery(
            "SELECT o FROM Order o", Order.class
        );
        return query.getResultList();
    }

    @Override
    public List<Order> findByCustomerEmail(String email) {
        TypedQuery<Order> query = em.createQuery(
            "SELECT o FROM Order o WHERE o.customerEmail = :email", Order.class
        );
        query.setParameter("email", email);
        return query.getResultList();
    }

    @Override
    public List<Order> findByStatus(OrderStatus status) {
        TypedQuery<Order> query = em.createQuery(
            "SELECT o FROM Order o WHERE o.status = :status", Order.class
        );
        query.setParameter("status", status);
        return query.getResultList();
    }

    @Override
    public List<Order> findOrdersWithItems() {
        TypedQuery<Order> query = em.createQuery(
            "SELECT DISTINCT o FROM Order o LEFT JOIN FETCH o.items", Order.class
        );
        return query.getResultList();
    }

    @Override
    public void delete(Long id) {
        findById(id).ifPresent(em::remove);
    }


    // Méthode d'agregation
    // Chiffre d'affaires total
    public BigDecimal getTotalRevenue() {
        TypedQuery<BigDecimal> query = em.createQuery(
            "SELECT SUM(o.totalAmount) FROM Order o WHERE o.status = :status", BigDecimal.class);
        query.setParameter("status", OrderStatus.DELIVERED);
        return query.getSingleResult();
    }

    // Nombre de commandes par statut
    public List<Object[]> countByStatus() {
        TypedQuery<Object[]> query = em.createQuery(
            "SELECT o.status, COUNT(o) FROM Order o GROUP BY o.status", Object[].class);
        return query.getResultList();
    }

    // Produits les plus commandés
    public List<Object[]> findMostOrderedProducts(int limit) {
        TypedQuery<Object[]> query = em.createQuery(
            "SELECT oi.product.name, SUM(oi.quantity) FROM OrderItem oi " +
            "GROUP BY oi.product ORDER BY SUM(oi.quantity) DESC", Object[].class);
        query.setMaxResults(limit);
        return query.getResultList();
    }
}
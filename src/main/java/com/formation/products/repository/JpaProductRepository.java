package com.formation.products.repository;

import com.formation.products.model.Product;
import com.formation.products.dto.CategoryStats;
import com.formation.products.model.Category;
import com.formation.products.model.Supplier;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class JpaProductRepository implements IProductRepository {

    @PersistenceContext(unitName = "productsPU")
    private EntityManager em;

    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            em.persist(product);  // Nouvelle entité
            return product;
        } else {
            return em.merge(product);  // Mise à jour
        }
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(em.find(Product.class, id));
    }

    @Override
    public List<Product> findAll() {
        String jpql = "SELECT p FROM Product p JOIN FETCH p.category LEFT JOIN FETCH p.supplier";
        return em.createQuery(jpql, Product.class).getResultList();
    }

    @Override
    public List<Product> findByCategory(Category category) {
        String jpql = "SELECT p FROM Product p WHERE p.category = :category";
        return em.createQuery(jpql, Product.class)
                 .setParameter("category", category)
                 .getResultList();
    }

    @Override
    public List<Product> findBySupplier(Supplier supplier) {
        String jpql = "SELECT p FROM Product p WHERE p.supplier = :supplier";
        return em.createQuery(jpql, Product.class)
                 .setParameter("supplier", supplier)
                 .getResultList();
    }

    @Override
    public List<Product> findByPriceRange(BigDecimal min, BigDecimal max) {
        String jpql = "SELECT p FROM Product p WHERE p.price BETWEEN :min AND :max ORDER BY p.price";
        return em.createQuery(jpql, Product.class)
                 .setParameter("min", min)
                 .setParameter("max", max)
                 .getResultList();
    }

    @Override
    public List<Product> searchByName(String keyword) {
        String jpql = "SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(:keyword)";
        return em.createQuery(jpql, Product.class)
                 .setParameter("keyword", "%" + keyword + "%")
                 .getResultList();
    }

    @Override
    public void delete(Long id) {
        findById(id).ifPresent(em::remove);
    }

    @Override
    public long count() {
        String jpql = "SELECT COUNT(p) FROM Product p";
        return em.createQuery(jpql, Long.class).getSingleResult();
    }

    // Methodes d'aggrégations
    // Nombre de products par category
    public List<Object[]> countByCategory() {
        String jpql = "SELECT p.category.name, COUNT(p) FROM Product p GROUP BY p.category.name";
        return em.createQuery(jpql, Object[].class).getResultList();
    }

    // Prix moyen par category
    public List<Object[]> averagePriceByCategory() {
        String jpql = "SELECT p.category.name, AVG(p.price) FROM Product p GROUP BY p.category.name";
        return em.createQuery(jpql, Object[].class).getResultList();
    }

    // Top N products les plus chers
    public List<Product> findTopExpensive(int limit) {
        TypedQuery<Product> query = em.createQuery("SELECT p FROM Product p ORDER BY p.price DESC", Product.class);
        query.setMaxResults(limit);
        return query.getResultList();
    }

    // Products jamais commandés
    // On compare Product avec la liste des produits déjà présents dans OrderItem
    public List<Product> findNeverOrderedProducts() {
        TypedQuery<Product> query = em.createQuery(
            "SELECT p FROM Product p WHERE p NOT IN (SELECT oi.product FROM OrderItem oi)", Product.class);
        return query.getResultList();
    }

    // Categories avec plus de N products
    // HAVING = filtre APRÈS agrégation
    // WHERE = filtre AVANT
    public List<Category> findCategoriesWithMinProducts(int minProducts) {
        TypedQuery<Category> query = em.createQuery(
            "SELECT c FROM Category c JOIN c.products p GROUP BY c HAVING COUNT(p) >= :minProducts", Category.class
        );
        query.setParameter("minProducts", (long) minProducts);
        return query.getResultList();
    }

    // Requête JPQL avec DTO: Implémentation
    // JPA appelle le constructeur du DTO : JPA appelle le constructeur du DTO
    @Override
    public List<CategoryStats> getCategoryStats() {

        return em.createQuery(
            "SELECT NEW com.formation.products.dto.CategoryStats(" +
            "p.category.name, COUNT(p), AVG(p.price)) " +
            "FROM Product p " +
            "GROUP BY p.category.name",
            CategoryStats.class
        ).getResultList();
    }

    @Override
    public List<Product> findAllSlow() {
        return em.createQuery("SELECT p FROM Product p", Product.class)
                .getResultList();
    }
}
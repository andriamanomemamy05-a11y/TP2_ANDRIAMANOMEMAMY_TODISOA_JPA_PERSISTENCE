package com.formation.products.repository;

import com.formation.products.model.Category;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class JpaCategoryRepository implements ICategoryRepository {

    @PersistenceContext(unitName = "productsPU")
    private EntityManager em;

    @Override
    public Category save(Category category) {
        if (category.getId() == null) {
            em.persist(category);
            return category;
        } else {
            return em.merge(category);
        }
    }

    @Override
    public Optional<Category> findById(Long id) {
        return Optional.ofNullable(em.find(Category.class, id));
    }

    @Override
    public List<Category> findAll() {
        return em.createQuery("SELECT c FROM Category c", Category.class).getResultList();
    }

    @Override
    public void delete(Long id) {
        findById(id).ifPresent(em::remove);
    }

    @Override
    public Optional<Category> findByName(String name) {
        List<Category> result = em.createQuery("SELECT c FROM Category c WHERE c.name = :name", Category.class)
                                  .setParameter("name", name)
                                  .getResultList();
        return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
    }
}
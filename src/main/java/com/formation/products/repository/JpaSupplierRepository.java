package com.formation.products.repository;

import com.formation.products.model.Supplier;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class JpaSupplierRepository implements ISupplierRepository {

    @PersistenceContext(unitName = "productsPU")
    private EntityManager em;

    @Override
    public Supplier save(Supplier supplier) {
        if (supplier.getId() == null) {
            em.persist(supplier);
            return supplier;
        } else {
            return em.merge(supplier);
        }
    }

    @Override
    public Optional<Supplier> findById(Long id) {
        return Optional.ofNullable(em.find(Supplier.class, id));
    }

    @Override
    public List<Supplier> findAll() {
        return em.createQuery("SELECT s FROM Supplier s", Supplier.class).getResultList();
    }

    @Override
    public void delete(Long id) {
        findById(id).ifPresent(em::remove);
    }
}
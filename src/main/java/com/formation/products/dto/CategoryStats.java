package com.formation.products.dto;

public class CategoryStats {

    private String category;
    private Long count;
    private Double totalPrice;

    // 🔥 CONSTRUCTEUR OBLIGATOIRE POUR JPA
    public CategoryStats(String category, Long count, Double totalPrice) {
        this.category = category;
        this.count = count;
        this.totalPrice = totalPrice;
    }

    // ⚠️ constructeur vide recommandé
    public CategoryStats() {
    }

    public String getCategory() {
        return category;
    }

    public Long getCount() {
        return count;
    }

    public Double getTotalPrice() {
        return totalPrice;
    }
}
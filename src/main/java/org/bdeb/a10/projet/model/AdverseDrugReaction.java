package org.bdeb.a10.projet.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

/**
 * Représente un effet indésirable lié à un médicament.
 */
@Entity
@Table(name = "adverse_drug_reactions")
public class AdverseDrugReaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "description", nullable = false, length = 255)
    private String description;

    @Column(name = "category", length = 100)
    private String category;

    // Constructeur sans argument obligatoire pour JPA
    public AdverseDrugReaction() {}

    public AdverseDrugReaction(Integer id, String description, String category) {
        this.id = id;
        this.description = description;
        this.category = category;
    }

    // Getters
    public Integer getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    // Setters
    public void setId(Integer id) {
        this.id = id;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    @Override
    public String toString() {
        return "AdverseDrugReaction{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", category='" + category + '\'' +
                '}';
    }
}

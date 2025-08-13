package org.bdeb.a10.projet.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

/**
 * Représente une interaction entre deux médicaments.
 */
@Entity
@Table(name = "interactions")
public class Interaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // clé primaire JPA

    @Column(name = "drug_a", nullable = false, length = 100)
    private String drugA;

    @Column(name = "drug_b", nullable = false, length = 100)
    private String drugB;

    @Column(name = "interaction_factor", nullable = false)
    private double interactionFactor;

    // Constructeur par défaut obligatoire pour JPA
    public Interaction() {}

    public Interaction(String drugA, String drugB, double interactionFactor) {
        this.drugA = drugA;
        this.drugB = drugB;
        this.interactionFactor = interactionFactor;
    }

    // Getters et setters
    public Long getId() {
        return id;
    }

    public String getDrugA() {
        return drugA;
    }

    public void setDrugA(String drugA) {
        this.drugA = drugA;
    }

    public String getDrugB() {
        return drugB;
    }

    public void setDrugB(String drugB) {
        this.drugB = drugB;
    }

    public double getInteractionFactor() {
        return interactionFactor;
    }

    public void setInteractionFactor(double interactionFactor) {
        this.interactionFactor = interactionFactor;
    }

    @Override
    public String toString() {
        return String.format("Interaction[drugA='%s', drugB='%s', factor=%.2f]",
                drugA, drugB, interactionFactor);
    }
}

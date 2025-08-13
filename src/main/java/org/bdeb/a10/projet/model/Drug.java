package org.bdeb.a10.projet.model;

import jakarta.persistence.*;

//import javax.persistence.*;

/**
 * Représente un médicament avec son nom et sa dose standard par kg.
 */
@Entity // Indique à JPA que cette classe correspond à une table dans la base de données
@Table(name = "drugs") // Nom de la table dans la base (par défaut : nom de la classe)
public class Drug {

    @Id // Indique la clé primaire
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID auto-incrémenté par la base
    private int id;

    @Column(nullable = false, length = 100) // Nom requis, taille max = 100 caractères
    private String name;

    @Column(name = "standard_dose", nullable = false) // Colonne renommée en standard_dose
    private double standardDose; // en mg/kg

    public Drug() {}

    public Drug(int id, String name, double standardDose) {
        this.id = id;
        this.name = name;
        this.standardDose = standardDose;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getStandardDose() {
        return standardDose;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setStandardDose(double standardDose) {
        this.standardDose = standardDose;
    }

    @Override
    public String toString() {
        return
                "id=" + id +
                ", name='" + name + '\'' +
                ", standardDose=" + standardDose ;
    }
}
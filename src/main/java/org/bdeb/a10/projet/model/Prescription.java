package org.bdeb.a10.projet.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

/**
 * Représente une prescription avec la dose finalement déterminée (FDD).
 */
@Entity
@Table(name = "prescriptions")
public class Prescription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @ManyToOne(optional = false)
    @JoinColumn(name = "drug_id")
    private Drug drug;

    @Column(name = "final_dose", nullable = false)
    private double finalDose; // en mg

    // Constructeur sans argument obligatoire pour JPA
    public Prescription() {}

    public Prescription(Integer id, Patient patient, Drug drug, double finalDose) {
        this.id = id;
        this.patient = patient;
        this.drug = drug;
        this.finalDose = finalDose;
    }

    // Getters
    public Integer getId() {
        return id;
    }

    public Patient getPatient() {
        return patient;
    }

    public Drug getDrug() {
        return drug;
    }

    public double getFinalDose() {
        return finalDose;
    }

    // Setters
    public void setId(Integer id) {
        this.id = id;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public void setDrug(Drug drug) {
        this.drug = drug;
    }

    public void setFinalDose(double finalDose) {
        this.finalDose = finalDose;
    }

    @Override
    public String toString() {
        return "Prescription{" +
                "id=" + id +
                ", patient=" + patient +
                ", drug=" + drug +
                ", finalDose=" + finalDose +
                '}';
    }
}

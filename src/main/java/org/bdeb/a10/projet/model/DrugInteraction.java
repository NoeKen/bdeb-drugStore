package org.bdeb.a10.projet.model;


/**
 * Représente une interaction entre deux médicaments.
 */
public class DrugInteraction {
    private int id;
    private String drugName;
    private String interactingDrug;
    private double interactionFactor;

    public DrugInteraction() {}

    public DrugInteraction(int id, String drugName, String interactingDrug, double interactionFactor) {
        this.id = id;
        this.drugName = drugName;
        this.interactingDrug = interactingDrug;
        this.interactionFactor = interactionFactor;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getDrugName() {
        return drugName;
    }

    public String getInteractingDrug() {
        return interactingDrug;
    }

    public double getInteractionFactor() {
        return interactionFactor;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setDrugName(String drugName) {
        this.drugName = drugName;
    }

    public void setInteractingDrug(String interactingDrug) {
        this.interactingDrug = interactingDrug;
    }

    public void setInteractionFactor(double interactionFactor) {
        this.interactionFactor = interactionFactor;
    }

    @Override
    public String toString() {
        return "DrugInteraction{" +
                "id=" + id +
                ", drugName='" + drugName + '\'' +
                ", interactingDrug='" + interactingDrug + '\'' +
                ", interactionFactor=" + interactionFactor +
                '}';
    }
}


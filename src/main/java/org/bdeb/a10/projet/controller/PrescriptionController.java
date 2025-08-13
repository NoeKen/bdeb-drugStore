package org.bdeb.a10.projet.controller;



import org.bdeb.a10.projet.dal.*;
import org.bdeb.a10.projet.model.Drug;
import org.bdeb.a10.projet.model.DrugInteraction;
import org.bdeb.a10.projet.model.Patient;
import org.bdeb.a10.projet.model.Prescription;
import org.bdeb.a10.projet.utils.DAOFactory;

import java.math.BigDecimal;
import java.util.Optional;

/**
 * Service responsable des opérations liées aux prescriptions :
 * - récupérer la dose standard (US1)
 * - calculer la dose ajustée (US2)
 * - créer / sauvegarder une prescription
 *
 * Utilise les DAO fournis par DAOFactory (Mock, JDBC, JPA selon configuration).
 */
public class PrescriptionController {


        private final IDrugDAO drugDAO;
        private final IDrugInteractionDAO interactionDAO;
        private final IPrescriptionDAO prescriptionDAO;

        public PrescriptionController() {
            this.drugDAO = DAOFactory.getDrugDAO();
            this.interactionDAO = DAOFactory.getDrugInteractionDAO();
            this.prescriptionDAO = DAOFactory.getPrescriptionDAO();
        }

    /**
         * US1: Récupère la dose standard (SD) pour un médicament donné.
         *
         * @param drugName nom du médicament (insensible à la casse)
         * @param weightKg poids du patient (kg)
         * @return Optional contenant la dose standard en mg si le médicament est trouvé, sinon empty
         */
        public Optional<BigDecimal> getStandardDoseFor(String drugName, double weightKg) {
            Drug drug = drugDAO.findDrugByName(drugName);
            if (drug == null) {
                return Optional.empty();
            }
            BigDecimal sd = DoseCalculator.calculateStandardDose(weightKg, drug.getStandardDose());
            return Optional.of(sd);
        }

        /**
         * US2: Calcule la dose ajustée (AD) en tenant compte d'un médicament concomitant.
         * Si aucune interaction trouvée, on considère le facteur = 1.0 (pas d'ajustement).
         *
         * @param drugName         médicament principal
         * @param interactingDrug  médicament concomitant
         * @param weightKg         poids du patient (kg)
         * @return Optional contenant AD en mg si le médicament principal existe, sinon empty
         */
        public Optional<BigDecimal> getAdjustedDoseFor(String drugName, String interactingDrug, double weightKg) {
            Drug drug = drugDAO.findDrugByName(drugName);
            if (drug == null) {
                return Optional.empty();
            }

            BigDecimal sd = DoseCalculator.calculateStandardDose(weightKg, drug.getStandardDose());

            // Cherche l'interaction (s'il en existe une). Si pas trouvée => factor = 1.0
            DrugInteraction di = interactionDAO.findInteraction(drugName, interactingDrug);
            double factor = (di != null) ? di.getInteractionFactor() : 1.0;

            BigDecimal ad = DoseCalculator.calculateAdjustedDose(sd, factor);
            return Optional.of(ad);
        }

        /**
         * Crée et sauvegarde une prescription dans le repository (Mock/JDBC/JPA).
         *
         * @param patient patient (objet complet)
         * @param drug    médicament (objet complet)
         * @param finalDoseMg dose finale en mg
         * @return la Prescription sauvegardée
         */
        public Prescription createAndSavePrescription(Patient patient, Drug drug, BigDecimal finalDoseMg) {
            // Crée un ID simple (si persistence y pourvoit, en JDBC/JPA l'id sera géré par la BD)
            int newId = (int) (Math.random() * 100000); // pour Mock; remplacer par auto-generated en vrai DB
            Prescription p = new Prescription(newId, patient, drug, finalDoseMg.doubleValue());
            prescriptionDAO.addPrescription(p);
            return p;
        }

    public IDrugDAO getDrugDAO() {
        return drugDAO;
    }

    public IDrugInteractionDAO getInteractionDAO() {
        return interactionDAO;
    }

    public IPrescriptionDAO getPrescriptionDAO() {
        return prescriptionDAO;
    }
}



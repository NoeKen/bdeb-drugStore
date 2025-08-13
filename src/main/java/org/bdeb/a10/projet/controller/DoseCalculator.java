package org.bdeb.a10.projet.controller;


import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Classe utilitaire pour calculer :
 * - la dose standard (SD = poids * doseParKg)
 * - la dose ajustée  (AD = SD * facteurInteraction)
 *
 * On utilise BigDecimal pour éviter les imprécisions des floats/doubles.
 */
public class DoseCalculator {

    private static final int SCALE = 6; // précision pour les calculs intermédiaires

    /**
     * Calcule la dose standard (SD) en mg.
     *
     * @param weightKg      poids du patient en kg
     * @param dosePerKgMg   dose standard par kg en mg/kg
     * @return SD en BigDecimal (mg), arrondi à 3 décimales
     */
    public static BigDecimal calculateStandardDose(double weightKg, double dosePerKgMg) {
        BigDecimal w = BigDecimal.valueOf(weightKg);
        BigDecimal dosePerKg = BigDecimal.valueOf(dosePerKgMg);
        BigDecimal sd = w.multiply(dosePerKg).setScale(SCALE, RoundingMode.HALF_UP);
        // retour arrondi raisonnable pour affichage
        return sd.setScale(3, RoundingMode.HALF_UP);
    }

    /**
     * Calcule la dose ajustée (AD) en appliquant le facteur d'interaction.
     *
     * AD = SD * facteur
     *
     * @param sdMg      dose standard en mg (BigDecimal)
     * @param factor    facteur d'interaction (ex: 0.9, 1.2 ...)
     * @return AD en BigDecimal (mg), arrondi à 3 décimales
     */
    public static BigDecimal calculateAdjustedDose(BigDecimal sdMg, double factor) {
        BigDecimal f = BigDecimal.valueOf(factor);
        BigDecimal ad = sdMg.multiply(f).setScale(SCALE, RoundingMode.HALF_UP);
        return ad.setScale(3, RoundingMode.HALF_UP);
    }
}


package org.bdeb.a10.projet.view;


import org.bdeb.a10.projet.controller.DrugController;
import org.bdeb.a10.projet.controller.PatientController;
import org.bdeb.a10.projet.controller.PrescriptionController;
import org.bdeb.a10.projet.model.Drug;
import org.bdeb.a10.projet.model.Patient;
import org.bdeb.a10.projet.model.Prescription;
import org.bdeb.a10.projet.utils.DAOFactory;
import org.bdeb.a10.projet.utils.DAOType;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

/**
 * Application console principale.
 * Permet à l'utilisateur de choisir les opérations à effectuer
 * et la source de données à utiliser.
 */
public class MainView {

        private static final Scanner scanner = new Scanner(System.in);
        private static PrescriptionController prescriptionController = new PrescriptionController();
        private static PatientController patientController = new PatientController();
        private static DrugController drugController = new DrugController();

        public static void start() {

            boolean running = true;

            System.out.println("===== DRUGSTORE APP =====");

            while (running) {
                afficherMenu();
                int choix = lireEntier("Votre choix : ");

                switch (choix) {
                    case 1:
                        choisirSourceDonnees();
                        break;
                    case 2:
                        executerUS1();
                        break;
                    case 3:
                        executerUS2();
                        break;
                    case 4:
                        executerUS3();
                        break;
                    case 5:
                        printAllDrugs();
                        break;
                    case 6:
                        printAllPatients();
                        break;
                    case 7:
                        running = false;
                        System.out.println("Fermeture de l'application...");
                        break;
                    default:
                        System.out.println("Choix invalide.");
                }

                if (running) {
                    System.out.print("\nVoulez-vous effectuer une autre opération ? (O/N) : ");
                    String rep = scanner.nextLine().trim().toUpperCase();
                    if (!rep.equals("O")) {
                        running = false;
                        System.out.println("Merci d'avoir utilisé Drugstore App.");
                    }
                }
            }
        }

        private static void afficherMenu() {
            System.out.println("\n----- MENU PRINCIPAL -----");
            System.out.println("1. Choisir la source de données (Actuelle: " + DAOFactoryTypeActuel() + ")");
            System.out.println("2. US1 - Obtenir la dose standard");
            System.out.println("3. US2 - Calculer la dose ajustée");
            System.out.println("4. US3 - Afficher un dossier patient");
            System.out.println("5. Afficher la liste des medicaments");
            System.out.println("6. Afficher la liste des patients");
            System.out.println("7. Quitter");
        }

        private static void choisirSourceDonnees() {
            System.out.println("\n--- Choix de la source de données ---");
            System.out.println("1. MockDB");
            System.out.println("2. JDBC");
            System.out.println("3. JPA");

            int choix = lireEntier("Votre choix : ");
            switch (choix) {
                case 1:
                    DAOFactory.setDAOType(DAOType.MOCK);
                    break;
                case 2:
                    DAOFactory.setDAOType(DAOType.JDBC);
                    break;
                case 3:
                    DAOFactory.setDAOType(DAOType.JPA);
                    break;
                default:
                    System.out.println("Choix invalide. Source inchangée.");
            }
            prescriptionController = new PrescriptionController();
            patientController = new PatientController();
            System.out.println("Source de données actuelle : " + DAOFactoryTypeActuel());
        }

        private static void executerUS1() {
            System.out.println("\n--- US1 : Obtenir la dose standard ---");
            String drugName = lireTexte("Nom du médicament : ");
            double weight = lireDouble("Poids du patient (kg) : ");

            Optional<BigDecimal> sd = prescriptionController.getStandardDoseFor(drugName, weight);
            if (sd.isPresent()) {
                System.out.println("Dose standard (mg) = " + sd.get());
            } else {
                System.out.println("Médicament introuvable.");
            }
        }

        private static void executerUS2() {
            System.out.println("\n--- US2 : Calculer la dose ajustée ---");
            String drugName = lireTexte("Nom du médicament principal : ");
            String interactingDrug = lireTexte("Nom du médicament concomitant : ");
            double weight = lireDouble("Poids du patient (kg) : ");

            Optional<BigDecimal> ad = prescriptionController.getAdjustedDoseFor(drugName, interactingDrug, weight);
            if (ad.isPresent()) {
                System.out.println("Dose ajustée (mg) = " + ad.get());

                // Sauvegarde possible dans prescription
                String save = lireTexte("Voulez-vous sauvegarder cette prescription ? (O/N) : ").toUpperCase();
                if (save.equals("O")) {
                    int patientId = lireEntier("ID du patient : ");
                    Patient patient = patientController.getPatientById(patientId).orElse(null);
                    if (patient == null) {
                        System.out.println("Patient introuvable, prescription non sauvegardée.");
                        return;
                    }
                    Drug drug = DAOFactory.getDrugDAO().findDrugByName(drugName);
                    Prescription presc = prescriptionController.createAndSavePrescription(patient, drug, ad.get());
                    System.out.println("Prescription sauvegardée : " + presc);
                }
            } else {
                System.out.println("Médicament principal introuvable.");
            }
        }

        private static void executerUS3() {
            System.out.println("\n--- US3 : Afficher un dossier patient ---");
            int patientId = lireEntier("ID du patient : ");
            patientController.getPatientById(patientId)
                    .ifPresentOrElse(
                            p -> System.out.println("Dossier patient : " + p),
                            () -> System.out.println("Patient introuvable.")
                    );
        }

        private static void printAllDrugs() {
            System.out.println("\n--- All drugs ---");
            List<Drug> drugs = drugController.getAllDrugs();
            for(Drug drug : drugs) {
                System.out.println(drug);
            }
        }

        private static void printAllPatients() {
            System.out.println("\n--- All patients ---");
            List<Patient> patients = patientController.getAllPatients();
            for(Patient patient : patients) {
                System.out.println(patient);
            }
        }

        private static int lireEntier(String message) {
            System.out.print(message);
            while (!scanner.hasNextInt()) {
                System.out.print("Veuillez entrer un nombre entier : ");
                scanner.next();
            }
            int val = scanner.nextInt();
            scanner.nextLine(); // vider le buffer
            return val;
        }

        private static double lireDouble(String message) {
            System.out.print(message);
            while (!scanner.hasNextDouble()) {
                System.out.print("Veuillez entrer un nombre valide : ");
                scanner.next();
            }
            double val = scanner.nextDouble();
            scanner.nextLine(); // vider le buffer
            return val;
        }

        private static String lireTexte(String message) {
            System.out.print(message);
            return scanner.nextLine();
        }

        private static String DAOFactoryTypeActuel() {
            return "Source: " + DAOFactory.getDAOType();
        }
}
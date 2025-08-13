package org.bdeb.a10.projet.dl.mock;



import org.bdeb.a10.projet.model.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Classe représentant une base de données simulée en mémoire.
 * Elle contient des données statiques pour tous les modèles.
 */
public class MockDB {

    public static final List<Drug> drugs = new ArrayList<>(Arrays.asList(
            new Drug(1, "Paracetamol", 15.0),
            new Drug(2, "Ibuprofen", 10.0),
            new Drug(3, "Amoxicillin", 25.0),
            new Drug(4, "Ciprofloxacin", 12.5),
            new Drug(5, "Metformin", 8.0),
            new Drug(6, "Aspirin", 5.0),
            new Drug(7, "Clarithromycin", 22.0),
            new Drug(8, "Azithromycin", 20.0),
            new Drug(9, "Omeprazole", 5.0),
            new Drug(10, "Simvastatin", 6.5)
    ));

    public static final List<DrugInteraction> drugInteractions = new ArrayList<>(Arrays.asList(
            new DrugInteraction(1, "Paracetamol", "Ibuprofen", 0.9),
            new DrugInteraction(2, "Amoxicillin", "Clarithromycin", 0.7),
            new DrugInteraction(3, "Ibuprofen", "Aspirin", 0.8),
            new DrugInteraction(4, "Omeprazole", "Metformin", 1.1),
            new DrugInteraction(5, "Ciprofloxacin", "Paracetamol", 1.0),
            new DrugInteraction(6, "Azithromycin", "Ibuprofen", 0.95),
            new DrugInteraction(7, "Simvastatin", "Omeprazole", 0.75),
            new DrugInteraction(8, "Clarithromycin", "Metformin", 1.2),
            new DrugInteraction(9, "Paracetamol", "Aspirin", 0.85),
            new DrugInteraction(10, "Ibuprofen", "Simvastatin", 1.05)
    ));

    public static final List<AdverseDrugReaction> adverseDrugReactions = new ArrayList<>(Arrays.asList(
            new AdverseDrugReaction(1, "Nausea", "Gastrointestinal"),
            new AdverseDrugReaction(2, "Drowsiness", "Neurological"),
            new AdverseDrugReaction(3, "Rash", "Dermatological"),
            new AdverseDrugReaction(4, "Diarrhea", "Gastrointestinal"),
            new AdverseDrugReaction(5, "Headache", "Neurological"),
            new AdverseDrugReaction(6, "Dizziness", "Neurological"),
            new AdverseDrugReaction(7, "Vomiting", "Gastrointestinal"),
            new AdverseDrugReaction(8, "Allergic reaction", "Immunological"),
            new AdverseDrugReaction(9, "Itching", "Dermatological"),
            new AdverseDrugReaction(10, "Fatigue", "General")
    ));

    public static final List<Patient> patients = new ArrayList<>(Arrays.asList(
            new Patient("Alice Brown", "514-123-0001", 28, 60.0, "Penicillin"),
            new Patient("Bob Smith", "514-123-0002", 45, 75.5, "None"),
            new Patient("Charlie Lee", "514-123-0003", 34, 82.3, "Aspirin"),
            new Patient("Diane Chen", "514-123-0004", 60, 70.0, "Metformin"),
            new Patient("Eric Johnson", "514-123-0005", 22, 68.5, "Ibuprofen"),
            new Patient("Fiona White", "514-123-0006", 39, 62.0, "None"),
            new Patient("George Martin", "514-123-0007", 55, 85.0, "Paracetamol"),
            new Patient("Hannah Scott", "514-123-0008", 31, 78.5, "Clarithromycin"),
            new Patient("Ian Turner", "514-123-0009", 48, 90.0, "None"),
            new Patient("Julia Davis", "514-123-0010", 36, 66.7, "Azithromycin")
    ));

    public static final List<Doctor> doctors = new ArrayList<>(Arrays.asList(
            new Doctor("Dr. Anne", "514-456-1001", "Cardiology"),
            new Doctor("Dr. Brian", "514-456-1002", "Internal Medicine"),
            new Doctor("Dr. Clara", "514-456-1003", "Infectiology"),
            new Doctor("Dr. David", "514-456-1004", "Pediatrics"),
            new Doctor("Dr. Emma", "514-456-1005", "General Practice"),
            new Doctor("Dr. Frank", "514-456-1006", "Nephrology"),
            new Doctor("Dr. Grace", "514-456-1007", "Pulmonology"),
            new Doctor("Dr. Henry", "514-456-1008", "Endocrinology"),
            new Doctor("Dr. Isabelle", "514-456-1009", "Neurology"),
            new Doctor("Dr. Jack", "514-456-1010", "Rheumatology")
    ));

    public static final List<Prescription> prescriptions = new ArrayList<>(Arrays.asList(
            new Prescription(1, patients.get(0), drugs.get(0), 900.0),
            new Prescription(2, patients.get(1), drugs.get(1), 750.0),
            new Prescription(3, patients.get(2), drugs.get(2), 1000.0),
            new Prescription(4, patients.get(3), drugs.get(3), 875.0),
            new Prescription(5, patients.get(4), drugs.get(4), 600.0),
            new Prescription(6, patients.get(5), drugs.get(5), 450.0),
            new Prescription(7, patients.get(6), drugs.get(6), 1320.0),
            new Prescription(8, patients.get(7), drugs.get(7), 1570.0),
            new Prescription(9, patients.get(8), drugs.get(8), 450.0),
            new Prescription(10, patients.get(9), drugs.get(9), 560.0)
    ));
}


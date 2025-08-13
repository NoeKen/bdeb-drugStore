package org.bdeb.a10.projet.utils;


// imports JDBC / JPA à ajouter plus tard

import org.bdeb.a10.projet.dal.*;
import org.bdeb.a10.projet.dl.jdbc.*;
import org.bdeb.a10.projet.dl.jpa.*;
import org.bdeb.a10.projet.dl.mock.*;


public class DAOFactory {

    // Type de DAO à utiliser (modifiable dynamiquement)
    private static DAOType type = DAOType.MOCK;

    public static void setDAOType(DAOType daoType) {
        type = daoType;
    }

    public static IDrugDAO getDrugDAO() {
        switch (type) {
            case JDBC:
                 return new DrugDAO_JDBC();
            case JPA:
                 return new DrugDAO_JPA();
            case MOCK:
            default:
                return new DrugDAO_Mock();
        }
    }

    public static IPatientDAO getPatientDAO() {
        switch (type) {
            case JDBC:
                 return new PatientDAO_JDBC();
            case JPA:
                 return new PatientDAO_JPA();
            case MOCK:
            default:
                return new PatientDAO_Mock();
        }
    }

    public static IDoctorDAO getDoctorDAO() {
        switch (type) {
            case JDBC:
                 return new DoctorDAO_JDBC();
            case JPA:
                 return new DoctorDAO_JPA();
            case MOCK:
            default:
                return new DoctorDAO_Mock();
        }
    }

    public static IPrescriptionDAO getPrescriptionDAO() {
        switch (type) {
            case JDBC:
                 return new PrescriptionDAO_JDBC();
            case JPA:
                 return new PrescriptionDAO_JPA();
            case MOCK:
            default:
                return new PrescriptionDAO_Mock();
        }
    }

    public static IDrugInteractionDAO getDrugInteractionDAO() {
        switch (type) {
            case JDBC:
                 return new DrugInteractionDAO_JDBC();
            case JPA:
                 return new DrugInteractionDAO_JPA();
            case MOCK:
            default:
                return new DrugInteractionDAO_Mock();
        }
    }

    public static IADR_DAO getADRDAO() {
        switch (type) {
            case JDBC:
                 return new ADR_DAO_JDBC();
            case JPA:
                 return new ADR_DAO_JPA();
            case MOCK:
            default:
                return new ADR_DAO_Mock();
        }
    }

    public static DAOType getDAOType() {
        return type;
    }
}

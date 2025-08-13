package org.bdeb.a10.projet.controller;

import org.bdeb.a10.projet.dal.IPatientDAO;
import org.bdeb.a10.projet.model.Patient;
import org.bdeb.a10.projet.utils.DAOFactory;

import java.util.List;
import java.util.Optional;

/**
 * Service pour gérer la récupération d'informations patients (US3).
 */
public class PatientController {



        private final IPatientDAO patientDAO;

        public PatientController() {
            this.patientDAO = DAOFactory.getPatientDAO();
        }

        /**
         * Récupère un patient par son id.
         *
         * @param id identifiant du patient (pour Mock, on utilise index+1 comme précédemment)
         * @return Optional contenant le patient si trouvé, sinon empty
         */
        public Optional<Patient> getPatientById(int id) {
            Patient p = patientDAO.findPatientById(id);
            return Optional.ofNullable(p);
        }
        public List<Patient> getAllPatients() {
            return patientDAO.getAllPatients();
        }
}
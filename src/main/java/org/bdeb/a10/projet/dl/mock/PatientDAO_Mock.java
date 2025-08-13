package org.bdeb.a10.projet.dl.mock;

import org.bdeb.a10.projet.dal.IPatientDAO;
import org.bdeb.a10.projet.model.Patient;


import java.util.List;

public class PatientDAO_Mock implements IPatientDAO {


    @Override
    public Patient findPatientByName(String name) {
        return MockDB.patients.stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Patient findPatientById(int id) {
        // Ici, l'ID est basé sur l'index + 1, car la classe Patient n'a pas de champ id explicite.
        if (id > 0 && id <= MockDB.patients.size()) {
            return MockDB.patients.get(id - 1);
        }
        return null;
    }

    @Override
    public List<Patient> getAllPatients() {
        return MockDB.patients;
    }

    @Override
    public void addPatient(Patient patient) {
        MockDB.patients.add(patient);
    }
}
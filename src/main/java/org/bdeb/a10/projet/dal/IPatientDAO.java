package org.bdeb.a10.projet.dal;


import org.bdeb.a10.projet.model.Patient;

import java.util.List;

public interface IPatientDAO {
    public Patient findPatientByName(String name);
    public Patient findPatientById(int id);
    public List<Patient> getAllPatients();
    public void addPatient(Patient patient);
}


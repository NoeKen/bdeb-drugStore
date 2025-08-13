package org.bdeb.a10.projet.dal;

import org.bdeb.a10.projet.model.Prescription;

import java.util.List;

public interface IPrescriptionDAO {
    public Prescription findPrescriptionById(int id);
    public List<Prescription> getAllPrescriptions();
    public void addPrescription(Prescription prescription);
}

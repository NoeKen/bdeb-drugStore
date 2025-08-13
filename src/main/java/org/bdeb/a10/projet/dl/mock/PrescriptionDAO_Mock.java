package org.bdeb.a10.projet.dl.mock;

import org.bdeb.a10.projet.dal.IPrescriptionDAO;
import org.bdeb.a10.projet.model.Prescription;

import java.util.List;

public class PrescriptionDAO_Mock implements IPrescriptionDAO {

    @Override
    public Prescription findPrescriptionById(int id) {
        return MockDB.prescriptions.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Prescription> getAllPrescriptions() {
        return MockDB.prescriptions;
    }

    @Override
    public void addPrescription(Prescription prescription) {
        MockDB.prescriptions.add(prescription);
    }
}

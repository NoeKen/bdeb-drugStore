package org.bdeb.a10.projet.dl.mock;

import org.bdeb.a10.projet.dal.IDrugDAO;
import org.bdeb.a10.projet.model.Drug;

import java.util.List;

public class DrugDAO_Mock implements IDrugDAO {
    @Override
    public Drug findDrugById(int id) {
        return MockDB.drugs.stream()
                .filter(drug -> drug.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Drug findDrugByName(String name) {
        return MockDB.drugs.stream()
                .filter(drug -> drug.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Drug> getAllDrugs() {
        return MockDB.drugs;
    }

    @Override
    public void addDrug(Drug drug) {
        MockDB.drugs.add(drug);
    }
}

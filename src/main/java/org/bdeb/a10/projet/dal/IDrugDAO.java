package org.bdeb.a10.projet.dal;

import org.bdeb.a10.projet.model.Drug;

import java.util.List;

public interface IDrugDAO {
    public Drug findDrugById(int id);
    public Drug findDrugByName(String name);
    public List<Drug> getAllDrugs();
    public void addDrug(Drug drug);
}

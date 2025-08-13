package org.bdeb.a10.projet.controller;

import org.bdeb.a10.projet.dal.IDrugDAO;
import org.bdeb.a10.projet.model.Drug;
import org.bdeb.a10.projet.utils.DAOFactory;

import java.util.List;

public class DrugController {
    private final IDrugDAO drugDAO;

    public DrugController (){
        this.drugDAO = DAOFactory.getDrugDAO();
    }

    public List<Drug>  getAllDrugs() {
        return drugDAO.getAllDrugs();
    }
}

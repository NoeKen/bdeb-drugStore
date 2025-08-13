package org.bdeb.a10.projet.dl.mock;

import org.bdeb.a10.projet.dal.IADR_DAO;
import org.bdeb.a10.projet.model.AdverseDrugReaction;

import java.util.List;

public class ADR_DAO_Mock implements IADR_DAO {

    @Override
    public List<AdverseDrugReaction> getAllADRs() {
        return MockDB.adverseDrugReactions;
    }

    @Override
    public void addADR(AdverseDrugReaction adr) {
        MockDB.adverseDrugReactions.add(adr);
    }
}

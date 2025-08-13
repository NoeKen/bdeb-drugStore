package org.bdeb.a10.projet.dal;

import org.bdeb.a10.projet.model.AdverseDrugReaction;

import java.util.List;

public interface IADR_DAO {
    List<AdverseDrugReaction> getAllADRs();
    void addADR(AdverseDrugReaction adr);
}

package org.bdeb.a10.projet.dl.mock;

import org.bdeb.a10.projet.dal.IDrugInteractionDAO;
import org.bdeb.a10.projet.model.DrugInteraction;

import java.util.List;

public class DrugInteractionDAO_Mock implements IDrugInteractionDAO {

    @Override
    public DrugInteraction findInteraction(String drugName, String interactingDrug) {
        return MockDB.drugInteractions.stream()
                .filter(inter -> inter.getDrugName().equalsIgnoreCase(drugName)
                        && inter.getInteractingDrug().equalsIgnoreCase(interactingDrug))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<DrugInteraction> getAllInteractions() {
        return MockDB.drugInteractions;
    }

    @Override
    public void addInteraction(DrugInteraction interaction) {
        MockDB.drugInteractions.add(interaction);
    }
}

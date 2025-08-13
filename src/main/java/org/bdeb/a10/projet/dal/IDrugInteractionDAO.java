package org.bdeb.a10.projet.dal;

import org.bdeb.a10.projet.model.DrugInteraction;

import java.util.List;

public interface IDrugInteractionDAO {
    public DrugInteraction findInteraction(String drugName, String interactingDrug);
    public List<DrugInteraction> getAllInteractions();
    public void addInteraction(DrugInteraction interaction);
}

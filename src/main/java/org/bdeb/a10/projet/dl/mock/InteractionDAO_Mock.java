package org.bdeb.a10.projet.dl.mock;

import org.bdeb.a10.projet.dal.IInteractionDAO;

import java.util.HashMap;
import java.util.Map;

public class InteractionDAO_Mock implements IInteractionDAO {

    private Map<String, Double> interactions = new HashMap<>();

    public InteractionDAO_Mock() {
        interactions.put("Paracetamol+Ibuprofen", 0.8);
        interactions.put("Ibuprofen+Paracetamol", 0.8);
    }

    @Override
    public double getInteractionFactor(String drugA, String drugB) {
        return interactions.getOrDefault(drugA + "+" + drugB, 1.0);
    }
}

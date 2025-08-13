package org.bdeb.a10.projet.dl.jpa;



import org.bdeb.a10.projet.dal.IDrugInteractionDAO;
import org.bdeb.a10.projet.model.DrugInteraction;

import jakarta.persistence.*;
import java.util.List;

public class DrugInteractionDAO_JPA implements IDrugInteractionDAO {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("DrugstorePU");

    @Override
    public DrugInteraction findInteraction(String drugName, String interactingDrug) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                            "SELECT di FROM DrugInteraction di WHERE LOWER(di.drugName) = LOWER(:drugName) AND LOWER(di.interactingDrug) = LOWER(:interactingDrug)",
                            DrugInteraction.class)
                    .setParameter("drugName", drugName)
                    .setParameter("interactingDrug", interactingDrug)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public List<DrugInteraction> getAllInteractions() {
        EntityManager em = emf.createEntityManager();
        List<DrugInteraction> list = em.createQuery("SELECT di FROM DrugInteraction di", DrugInteraction.class).getResultList();
        em.close();
        return list;
    }



    @Override
    public void addInteraction(DrugInteraction interaction) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(interaction);
        em.getTransaction().commit();
        em.close();
    }
}


package org.bdeb.a10.projet.dl.jpa;


import org.bdeb.a10.projet.dal.IADR_DAO;
import org.bdeb.a10.projet.model.AdverseDrugReaction;

import jakarta.persistence.*;
import java.util.List;

public class ADR_DAO_JPA implements IADR_DAO {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("DrugstorePU");

    @Override
    public List<AdverseDrugReaction> getAllADRs() {
        EntityManager em = emf.createEntityManager();
        List<AdverseDrugReaction> list = em.createQuery("SELECT a FROM AdverseDrugReaction a", AdverseDrugReaction.class).getResultList();
        em.close();
        return list;
    }

    @Override
    public void addADR(AdverseDrugReaction adr) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(adr);
        em.getTransaction().commit();
        em.close();
    }
}


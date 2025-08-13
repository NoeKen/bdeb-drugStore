package org.bdeb.a10.projet.dl.jpa;


//import dal.IDrugDAO;
//import model.Drug;

import org.bdeb.a10.projet.dal.IDrugDAO;
import org.bdeb.a10.projet.model.Drug;

import jakarta.persistence.*;
import java.util.List;

public class DrugDAO_JPA implements IDrugDAO {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("DrugstorePU");

    @Override
    public Drug findDrugById(int id) {
        EntityManager em = emf.createEntityManager();
        Drug drug = em.find(Drug.class, id);
        em.close();
        return drug;
    }

    @Override
    public Drug findDrugByName(String name) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT d FROM Drug d WHERE LOWER(d.name) = LOWER(:name)", Drug.class)
                    .setParameter("name", name)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public List<Drug> getAllDrugs() {
        EntityManager em = emf.createEntityManager();
        List<Drug> drugs = em.createQuery("SELECT d FROM Drug d", Drug.class).getResultList();
        em.close();
        return drugs;
    }

    @Override
    public void addDrug(Drug drug) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(drug);
        em.getTransaction().commit();
        em.close();
    }
}


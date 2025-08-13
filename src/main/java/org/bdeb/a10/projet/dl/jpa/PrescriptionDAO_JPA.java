package org.bdeb.a10.projet.dl.jpa;


import org.bdeb.a10.projet.dal.IPrescriptionDAO;
import org.bdeb.a10.projet.model.Prescription;

import jakarta.persistence.*;
import java.util.List;

public class PrescriptionDAO_JPA implements IPrescriptionDAO {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("DrugstorePU");

    @Override
    public Prescription findPrescriptionById(int id) {
        EntityManager em = emf.createEntityManager();
        Prescription p = em.find(Prescription.class, id);
        em.close();
        return p;
    }

    @Override
    public List<Prescription> getAllPrescriptions() {
        EntityManager em = emf.createEntityManager();
        List<Prescription> list = em.createQuery("SELECT p FROM Prescription p", Prescription.class).getResultList();
        em.close();
        return list;
    }


    @Override
    public void addPrescription(Prescription prescription) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(prescription);
        em.getTransaction().commit();
        em.close();
    }
}

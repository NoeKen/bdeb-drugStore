package org.bdeb.a10.projet.dl.jpa;



import org.bdeb.a10.projet.dal.IPatientDAO;
import org.bdeb.a10.projet.model.Patient;

import jakarta.persistence.*;
import java.util.List;

public class PatientDAO_JPA implements IPatientDAO {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("DrugstorePU");

    @Override
    public Patient findPatientByName(String name) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT p FROM Patient p WHERE LOWER(p.name) = LOWER(:name)", Patient.class)
                    .setParameter("name", name)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public Patient findPatientById(int id) {
        EntityManager em = emf.createEntityManager();
        Patient patient = em.find(Patient.class, id);
        em.close();
        return patient;
    }

    @Override
    public List<Patient> getAllPatients() {
        EntityManager em = emf.createEntityManager();
        List<Patient> list = em.createQuery("SELECT p FROM Patient p", Patient.class).getResultList();
        em.close();
        return list;
    }

    @Override
    public void addPatient(Patient patient) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(patient);
        em.getTransaction().commit();
        em.close();
    }
}

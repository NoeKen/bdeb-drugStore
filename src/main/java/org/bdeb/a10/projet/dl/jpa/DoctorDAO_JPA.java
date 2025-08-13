package org.bdeb.a10.projet.dl.jpa;


import jakarta.persistence.EntityManager;
import org.bdeb.a10.projet.dal.IDoctorDAO;
import org.bdeb.a10.projet.model.Doctor;

import jakarta.persistence.*;
import java.util.List;

public class DoctorDAO_JPA implements IDoctorDAO {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("DrugstorePU");

    @Override
    public Doctor findDoctorByName(String name) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT d FROM Doctor d WHERE LOWER(d.name) = LOWER(:name)", Doctor.class)
                    .setParameter("name", name)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public List<Doctor> getAllDoctors() {
        EntityManager em = emf.createEntityManager();
        List<Doctor> list = em.createQuery("SELECT d FROM Doctor d", Doctor.class).getResultList();
        em.close();
        return list;
    }

    @Override
    public void addDoctor(Doctor doctor) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(doctor);
        em.getTransaction().commit();
        em.close();
    }
}


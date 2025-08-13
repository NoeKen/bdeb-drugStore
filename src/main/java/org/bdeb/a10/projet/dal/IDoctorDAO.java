package org.bdeb.a10.projet.dal;

import org.bdeb.a10.projet.model.Doctor;

import java.util.List;

public interface IDoctorDAO {
    public Doctor findDoctorByName(String name);
    public List<Doctor> getAllDoctors();
    public void addDoctor(Doctor doctor);
}

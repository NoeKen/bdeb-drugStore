package org.bdeb.a10.projet.dl.mock;

import org.bdeb.a10.projet.dal.IDoctorDAO;
import org.bdeb.a10.projet.model.Doctor;

import java.util.List;

public class DoctorDAO_Mock implements IDoctorDAO {

    @Override
    public Doctor findDoctorByName(String name) {
        return MockDB.doctors.stream()
                .filter(d -> d.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Doctor> getAllDoctors() {
        return MockDB.doctors;
    }

    @Override
    public void addDoctor(Doctor doctor) {
        MockDB.doctors.add(doctor);
    }
}
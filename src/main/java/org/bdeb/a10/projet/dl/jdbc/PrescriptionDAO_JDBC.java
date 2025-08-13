package org.bdeb.a10.projet.dl.jdbc;


import org.bdeb.a10.projet.dal.IPrescriptionDAO;
import org.bdeb.a10.projet.model.Drug;
import org.bdeb.a10.projet.model.Patient;
import org.bdeb.a10.projet.model.Prescription;
import org.bdeb.a10.projet.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PrescriptionDAO_JDBC implements IPrescriptionDAO {

    @Override
    public Prescription findPrescriptionById(int id) {
        String sql = "SELECT * FROM prescriptions WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Patient patient = new Patient(rs.getString("patient_name"), rs.getString("patient_tel"),
                        rs.getInt("patient_age"), rs.getDouble("patient_weight"), rs.getString("patient_allergies"));

                Drug drug = new Drug(rs.getInt("drug_id"), rs.getString("drug_name"), rs.getDouble("standard_dose"));

                return new Prescription(rs.getInt("id"), patient, drug, rs.getDouble("final_dose"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Prescription> getAllPrescriptions() {
        List<Prescription> list = new ArrayList<>();
        String sql = "SELECT * FROM prescriptions";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Patient patient = new Patient(rs.getString("patient_name"), rs.getString("patient_tel"),
                        rs.getInt("patient_age"), rs.getDouble("patient_weight"), rs.getString("patient_allergies"));

                Drug drug = new Drug(rs.getInt("drug_id"), rs.getString("drug_name"), rs.getDouble("standard_dose"));

                list.add(new Prescription(rs.getInt("id"), patient, drug, rs.getDouble("final_dose")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void addPrescription(Prescription prescription) {
        String sql = "INSERT INTO prescriptions (patient_name, patient_tel, patient_age, patient_weight, patient_allergies, drug_id, drug_name, standard_dose, final_dose) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, prescription.getPatient().getName());
            stmt.setString(2, prescription.getPatient().getTel());
            stmt.setInt(3, prescription.getPatient().getAge());
            stmt.setDouble(4, prescription.getPatient().getWeight());
            stmt.setString(5, prescription.getPatient().getAllergies());
            stmt.setInt(6, prescription.getDrug().getId());
            stmt.setString(7, prescription.getDrug().getName());
            stmt.setDouble(8, prescription.getDrug().getStandardDose());
            stmt.setDouble(9, prescription.getFinalDose());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

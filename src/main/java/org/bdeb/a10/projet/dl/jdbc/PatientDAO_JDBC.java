package org.bdeb.a10.projet.dl.jdbc;



import org.bdeb.a10.projet.dal.IPatientDAO;
import org.bdeb.a10.projet.model.Patient;
import org.bdeb.a10.projet.utils.DBConnection;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO_JDBC implements IPatientDAO {

    @Override
    public Patient findPatientByName(String name) {
        String sql = "SELECT * FROM patients WHERE name = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Patient(rs.getString("name"), rs.getString("tel"),
                        rs.getInt("age"), rs.getDouble("weight"), rs.getString("allergies"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Patient findPatientById(int id) {
        String sql = "SELECT * FROM patients WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Patient(rs.getString("name"), rs.getString("tel"),
                        rs.getInt("age"), rs.getDouble("weight"), rs.getString("allergies"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Patient> getAllPatients() {
        List<Patient> list = new ArrayList<>();
        String sql = "SELECT * FROM patients";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Patient(rs.getString("name"), rs.getString("tel"),
                        rs.getInt("age"), rs.getDouble("weight"), rs.getString("allergies")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void addPatient(Patient patient) {
        String sql = "INSERT INTO patients (name, tel, age, weight, allergies) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, patient.getName());
            stmt.setString(2, patient.getTel());
            stmt.setInt(3, patient.getAge());
            stmt.setDouble(4, patient.getWeight());
            stmt.setString(5, patient.getAllergies());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}



package org.bdeb.a10.projet.dl.jdbc;


import org.bdeb.a10.projet.dal.IDoctorDAO;
import org.bdeb.a10.projet.model.Doctor;
import org.bdeb.a10.projet.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO_JDBC implements IDoctorDAO {

    @Override
    public Doctor findDoctorByName(String name) {
        String sql = "SELECT * FROM doctors WHERE name = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Doctor(rs.getString("name"), rs.getString("tel"), rs.getString("skill"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Doctor> getAllDoctors() {
        List<Doctor> list = new ArrayList<>();
        String sql = "SELECT * FROM doctors";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Doctor(rs.getString("name"), rs.getString("tel"), rs.getString("skill")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void addDoctor(Doctor doctor) {
        String sql = "INSERT INTO doctors (name, tel, skill) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, doctor.getName());
            stmt.setString(2, doctor.getTel());
            stmt.setString(3, doctor.getSkill());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


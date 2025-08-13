package org.bdeb.a10.projet.dl.jdbc;



import org.bdeb.a10.projet.dal.IDrugDAO;
import org.bdeb.a10.projet.model.Drug;
import org.bdeb.a10.projet.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DrugDAO_JDBC implements IDrugDAO {

    @Override
    public Drug findDrugById(int id) {
        String sql = "SELECT * FROM drugs WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Drug(rs.getInt("id"), rs.getString("name"), rs.getDouble("standard_dose"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Drug findDrugByName(String name) {
        String sql = "SELECT * FROM drugs WHERE name = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, name);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Drug(rs.getInt("id"), rs.getString("name"), rs.getDouble("standard_dose"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Drug> getAllDrugs() {
        List<Drug> list = new ArrayList<>();
        String sql = "SELECT * FROM drugs";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Drug(rs.getInt("id"), rs.getString("name"), rs.getDouble("standard_dose")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void addDrug(Drug drug) {
        String sql = "INSERT INTO drugs (name, standard_dose) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, drug.getName());
            stmt.setDouble(2, drug.getStandardDose());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

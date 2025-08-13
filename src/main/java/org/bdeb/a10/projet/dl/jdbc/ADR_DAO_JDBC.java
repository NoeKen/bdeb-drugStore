package org.bdeb.a10.projet.dl.jdbc;


import org.bdeb.a10.projet.dal.IADR_DAO;
import org.bdeb.a10.projet.model.AdverseDrugReaction;
import org.bdeb.a10.projet.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ADR_DAO_JDBC implements IADR_DAO {

    @Override
    public List<AdverseDrugReaction> getAllADRs() {
        List<AdverseDrugReaction> list = new ArrayList<>();
        String sql = "SELECT * FROM adverse_drug_reactions";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new AdverseDrugReaction(rs.getInt("id"), rs.getString("description"), rs.getString("category")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void addADR(AdverseDrugReaction adr) {
        String sql = "INSERT INTO adverse_drug_reactions (description, category) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, adr.getDescription());
            stmt.setString(2, adr.getCategory());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


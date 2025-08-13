package org.bdeb.a10.projet.dl.jdbc;



import org.bdeb.a10.projet.dal.IDrugInteractionDAO;
import org.bdeb.a10.projet.model.DrugInteraction;
import org.bdeb.a10.projet.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DrugInteractionDAO_JDBC implements IDrugInteractionDAO {

    @Override
    public DrugInteraction findInteraction(String drugName, String interactingDrug) {
        String sql = "SELECT * FROM drug_interactions WHERE drug_name = ? AND interacting_drug = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, drugName);
            stmt.setString(2, interactingDrug);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new DrugInteraction(rs.getInt("id"), rs.getString("drug_name"),
                        rs.getString("interacting_drug"), rs.getDouble("interaction_factor"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<DrugInteraction> getAllInteractions() {
        List<DrugInteraction> list = new ArrayList<>();
        String sql = "SELECT * FROM drug_interactions";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new DrugInteraction(rs.getInt("id"), rs.getString("drug_name"),
                        rs.getString("interacting_drug"), rs.getDouble("interaction_factor")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void addInteraction(DrugInteraction interaction) {
        String sql = "INSERT INTO drug_interactions (drug_name, interacting_drug, interaction_factor) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, interaction.getDrugName());
            stmt.setString(2, interaction.getInteractingDrug());
            stmt.setDouble(3, interaction.getInteractionFactor());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}


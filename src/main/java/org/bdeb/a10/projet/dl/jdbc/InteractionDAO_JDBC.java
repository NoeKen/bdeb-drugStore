package org.bdeb.a10.projet.dl.jdbc;



import org.bdeb.a10.projet.dal.IInteractionDAO;
import org.bdeb.a10.projet.utils.DBConnection;

import java.sql.*;

public class InteractionDAO_JDBC implements IInteractionDAO {

    @Override
    public double getInteractionFactor(String drugA, String drugB) {
        String sql = "SELECT factor FROM interactions WHERE drug_a = ? AND drug_b = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, drugA);
            stmt.setString(2, drugB);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getDouble("factor");
            }

        } catch (SQLException e) {
            System.err.println("Erreur InteractionDAO_JDBC: " + e.getMessage());
        }
        return 1.0;
    }
}


package ma.repository;

import ma.entities.classes.Antecedent;
import ma.entities.enums.NiveauDeRisque;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static ma.conf.DbConnection.getConnection;

public class AntecedentRepository {


    public List<Antecedent> findAll() {
        List<Antecedent> list = new ArrayList<>();
        String sql = "SELECT * FROM antecedent";
        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Antecedent(
                        rs.getLong("id_antecedent"),
                        rs.getString("nom"),
                        rs.getString("categorie"),
                        NiveauDeRisque.valueOf(rs.getString("niveau_de_risque"))
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean save(Antecedent a) {
        String sql = "INSERT INTO antecedent (nom, categorie, niveau_de_risque) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getNom());
            ps.setString(2, a.getCategorie());
            ps.setString(3, a.getNiveauDeRisque().name());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean update(Antecedent a) {
        String sql = "UPDATE antecedent SET nom=?, categorie=?, niveau_de_risque=? WHERE id_antecedent=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getNom());
            ps.setString(2, a.getCategorie());
            ps.setString(3, a.getNiveauDeRisque().name());
            ps.setLong(4, a.getId_Antecedent());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(Long id) {
        String sql = "DELETE FROM antecedent WHERE id_antecedent=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}

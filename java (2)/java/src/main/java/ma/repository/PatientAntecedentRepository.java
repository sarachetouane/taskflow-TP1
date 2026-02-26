package ma.repository;

import ma.entities.classes.Antecedent;
import ma.entities.enums.NiveauDeRisque;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static ma.conf.DbConnection.getConnection;

public class PatientAntecedentRepository {

    public List<Antecedent> findByPatientId(Long idPatient) {
        List<Antecedent> list = new ArrayList<>();

        String sql = """
            SELECT a.*
            FROM antecedent a
            JOIN patient_antecedent pa
                 ON a.id_antecedent = pa.idAntecedent
            WHERE pa.idPatient = ?
        """;

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setLong(1, idPatient);
            ResultSet rs = ps.executeQuery();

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

    public void add(Long idPatient, Long idAntecedent) {
        String sql = "INSERT IGNORE INTO patient_antecedent (idPatient, idAntecedent, dateAjout) VALUES (?, ?, CURDATE())";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setLong(1, idPatient);
            ps.setLong(2, idAntecedent);

            int rows = ps.executeUpdate();
            if (rows == 0) {
                System.out.println("Cet antécédent est déjà lié au patient !");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void delete(Long idPatient, Long idAntecedent) {
        String sql = "DELETE FROM patient_antecedent WHERE idPatient =? AND idAntecedent=?";

        try (Connection c = getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setLong(1, idPatient);
            ps.setLong(2, idAntecedent);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

package ma.cabinetDentaire.repository.modules.Utilisateur;

import ma.cabinetDentaire.conf.DatabaseConnection;
import ma.cabinetDentaire.entities.Utilisateur;
import ma.cabinetDentaire.entities.enums.Sexe;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UtilisateurRepositoryImpl implements UtilisateurRepository {

    // utilisé pour le login
    @Override
    public Utilisateur findByEmailAndPassword(String email, String motDePasse) {

        String sql = "SELECT * FROM utilisateur WHERE email = ? AND motDePass = ?";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setString(1, email);
            ps.setString(2, motDePasse);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    Utilisateur u = new Utilisateur();
                    u.setIdUser(rs.getLong("idUser"));
                    u.setNom(rs.getString("nom"));
                    u.setEmail(rs.getString("email"));
                    u.setMotDePass(rs.getString("motDePass"));
                    return u;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }


}

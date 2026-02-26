package ma.cabinetDentaire.repository.modules.Secretaire;

import ma.cabinetDentaire.conf.DatabaseConnection;
import ma.cabinetDentaire.entities.Secretaire;
import ma.cabinetDentaire.entities.enums.Sexe;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SecretaireRepositoryImpl implements SecretaireRepository {



    private static final String INSERT_UTILISATEUR = """
        INSERT INTO utilisateur
        (nom, email, adresse, cin, tel, sexe, login, motDePass, dateNaissance)
        VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
    """;

    private static final String INSERT_STAFF = """
        INSERT INTO staff
        (idUser, salaire, prime, dateRecrutement, soldeConge)
        VALUES (?, ?, ?, ?, ?)
    """;

    private static final String INSERT_SECRETAIRE = """
        INSERT INTO secretaire
        (idUser, numCNSS, commission)
        VALUES (?, ?, ?)
    """;



    private static final String SELECT_BASE = """
        SELECT u.*, s.*, sec.numCNSS, sec.commission
        FROM utilisateur u
        JOIN staff s ON u.idUser = s.idUser
        JOIN secretaire sec ON u.idUser = sec.idUser
    """;

    private static final String DELETE_SECRETAIRE =
            "DELETE FROM utilisateur WHERE idUser = ?";

    private static final String insertRole = """
        INSERT INTO utilisateurrole (idUser, idRole)
        VALUES (?, ?)
    """;



    @Override
    public void create(Secretaire secretaire) {

        Connection c = null;

        try {
            c = DatabaseConnection.getConnection();
            c.setAutoCommit(false);


            Long idUser;

            try (PreparedStatement ps = c.prepareStatement(
                    INSERT_UTILISATEUR, Statement.RETURN_GENERATED_KEYS)) {

                ps.setString(1, secretaire.getNom());
                ps.setString(2, secretaire.getEmail());
                ps.setString(3, secretaire.getAdresse());
                ps.setString(4, secretaire.getCin());
                ps.setString(5, secretaire.getTel());
                ps.setString(6, secretaire.getSexe().name());
                ps.setString(7, secretaire.getLogin());
                ps.setString(8, secretaire.getMotDePass());
                ps.setDate(9, Date.valueOf(secretaire.getDateNaissance()));

                ps.executeUpdate();

                ResultSet rs = ps.getGeneratedKeys();
                if (!rs.next())
                    throw new SQLException("ID utilisateur non généré");

                idUser = rs.getLong(1);
                secretaire.setIdUser(idUser);
            }


            try (PreparedStatement ps = c.prepareStatement(INSERT_STAFF)) {

                ps.setLong(1, secretaire.getIdUser());
                ps.setDouble(2, secretaire.getSalaire());
                ps.setDouble(3, secretaire.getPrime());
                ps.setDate(4, Date.valueOf(secretaire.getDateRecrutement()));
                ps.setInt(5, secretaire.getSoldeConge());

                ps.executeUpdate();
            }


            try (PreparedStatement ps = c.prepareStatement(INSERT_SECRETAIRE)) {

                ps.setLong(1, secretaire.getIdUser());
                ps.setString(2, secretaire.getNumCNSS());
                ps.setDouble(3, secretaire.getCommission());

                ps.executeUpdate();
            }
            try(PreparedStatement psRole = c.prepareStatement(insertRole)) {
                psRole.setLong(1, secretaire.getIdUser());
                psRole.setInt(2, 2);
                psRole.executeUpdate();
            }

            c.commit();

        } catch (Exception e) {
            try {
                if (c != null) c.rollback();
            } catch (SQLException ignored) {}
            throw new RuntimeException("Erreur CREATE Secretaire", e);
        } finally {
            try {
                if (c != null) c.setAutoCommit(true);
            } catch (SQLException ignored) {}
        }
    }



    @Override
    public Optional<Secretaire> findById(Long id) {
        return findOne(" WHERE u.idUser = ?", id);
    }

    @Override
    public Optional<Secretaire> findByLogin(String login) {
        return findOne(" WHERE u.login = ?", login);
    }

    @Override
    public Optional<Secretaire> findByCin(String cin) {
        return findOne(" WHERE u.cin = ?", cin);
    }

    private Optional<Secretaire> findOne(String where, Object param) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(SELECT_BASE + where)) {

            ps.setObject(1, param);
            ResultSet rs = ps.executeQuery();

            return rs.next()
                    ? Optional.of(mapSecretaire(rs))
                    : Optional.empty();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur READ Secretaire", e);
        }
    }

    @Override
    public List<Secretaire> findAll() {
        List<Secretaire> list = new ArrayList<>();

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(SELECT_BASE);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapSecretaire(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur findAll Secretaire", e);
        }

        return list;
    }

    @Override
    public List<Secretaire> findAllByNomContaining(String nom) {
        List<Secretaire> list = new ArrayList<>();

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps =
                     c.prepareStatement(SELECT_BASE + " WHERE u.nom LIKE ?")) {

            ps.setString(1, "%" + nom + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapSecretaire(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur findAllByNomContaining Secretaire", e);
        }

        return list;
    }



    @Override
    public void update(Secretaire secretaire) {

        String sqlUser = """
        UPDATE utilisateur
        SET nom = ?, email = ?, adresse = ?, cin = ?, tel = ?, sexe = ?, 
            login = ?, motDePass = ?, dateNaissance = ?
        WHERE idUser = ?
    """;

        String sqlStaff = """
        UPDATE staff
        SET salaire = ?, prime = ?, dateRecrutement = ?, soldeConge = ?
        WHERE idUser = ?
    """;

        String sqlSecretaire = """
        UPDATE secretaire
        SET numCNSS = ?, commission = ?
        WHERE idUser = ?
    """;

        try (Connection c = DatabaseConnection.getConnection()) {

            c.setAutoCommit(false);


            try (PreparedStatement ps = c.prepareStatement(sqlUser)) {
                ps.setString(1, secretaire.getNom());
                ps.setString(2, secretaire.getEmail());
                ps.setString(3, secretaire.getAdresse());
                ps.setString(4, secretaire.getCin());
                ps.setString(5, secretaire.getTel());
                ps.setString(6, secretaire.getSexe().name());
                ps.setString(7, secretaire.getLogin());
                ps.setString(8, secretaire.getMotDePass());
                ps.setDate(9, java.sql.Date.valueOf(secretaire.getDateNaissance()));
                ps.setLong(10, secretaire.getIdUser());
                ps.executeUpdate();
            }


            try (PreparedStatement ps = c.prepareStatement(sqlStaff)) {
                ps.setDouble(1, secretaire.getSalaire());
                ps.setDouble(2, secretaire.getPrime());
                ps.setDate(3, java.sql.Date.valueOf(secretaire.getDateRecrutement()));
                ps.setInt(4, secretaire.getSoldeConge());
                ps.setLong(5, secretaire.getIdUser());
                ps.executeUpdate();
            }


            try (PreparedStatement ps = c.prepareStatement(sqlSecretaire)) {
                ps.setString(1, secretaire.getNumCNSS());
                ps.setDouble(2, secretaire.getCommission());
                ps.setLong(3, secretaire.getIdUser());
                ps.executeUpdate();
            }

            c.commit();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur update Secretaire (transaction)", e);
        }
    }




    @Override
    public void delete(Secretaire secretaire) {
        deleteById(secretaire.getIdUser());
    }

    @Override
    public void deleteById(Long id) {

        String sqlSecretaire = "DELETE FROM secretaire WHERE idUser = ?";
        String sqlStaff = "DELETE FROM staff WHERE idUser = ?";
        String sqlUser = "DELETE FROM utilisateur WHERE idUser = ?";

        try (Connection c = DatabaseConnection.getConnection()) {

            c.setAutoCommit(false);


            try (PreparedStatement ps = c.prepareStatement(sqlSecretaire)) {
                ps.setLong(1, id);
                ps.executeUpdate();
            }


            try (PreparedStatement ps = c.prepareStatement(sqlStaff)) {
                ps.setLong(1, id);
                ps.executeUpdate();
            }


            try (PreparedStatement ps = c.prepareStatement(sqlUser)) {
                ps.setLong(1, id);
                ps.executeUpdate();
            }

            c.commit();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur delete Secretaire (transaction)", e);
        }
    }




    private Secretaire mapSecretaire(ResultSet rs) throws SQLException {
        return new Secretaire(
                rs.getLong("idUser"),
                rs.getString("nom"),
                rs.getString("email"),
                rs.getString("adresse"),
                rs.getString("cin"),
                rs.getString("tel"),
                Sexe.valueOf(rs.getString("sexe")),
                rs.getString("login"),
                rs.getString("motDePass"),
                rs.getDate("lastLoginDate") != null
                        ? rs.getDate("lastLoginDate").toLocalDate()
                        : null,
                rs.getDate("dateNaissance").toLocalDate(),
                rs.getDouble("salaire"),
                rs.getDouble("prime"),
                rs.getDate("dateRecrutement").toLocalDate(),
                rs.getInt("soldeConge"),
                rs.getString("numCNSS"),
                rs.getDouble("commission")
        );
    }
}

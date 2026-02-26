package ma.cabinetDentaire.repository.modules.Medecin;

import ma.cabinetDentaire.conf.DatabaseConnection;
import ma.cabinetDentaire.entities.Medecin;
import ma.cabinetDentaire.entities.enums.Sexe;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class MedecinRepositoryImpl implements MedecinRepository {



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

    private static final String INSERT_MEDECIN = """
            INSERT INTO medecin
            (idUser, specialite)
            VALUES (?, ?)
            """;



    private static final String SELECT_BASE = """
            SELECT u.*, s.*, m.specialite
            FROM utilisateur u
            JOIN staff s ON u.idUser = s.idUser
            JOIN medecin m ON u.idUser = m.idUser
            """;

    private static final String DELETE_MEDECIN =
            "DELETE FROM utilisateur WHERE idUser = ?";

    private static final String insertRole = """
        INSERT INTO utilisateurrole (idUser, idRole)
        VALUES (?, ?)
    """;



    @Override
    public void create(Medecin medecin) {

        Connection c = null;

        try {
            c = DatabaseConnection.getConnection();
            c.setAutoCommit(false);


            try (PreparedStatement ps = c.prepareStatement(
                    INSERT_UTILISATEUR, Statement.RETURN_GENERATED_KEYS)) {

                ps.setString(1, medecin.getNom());
                ps.setString(2, medecin.getEmail());
                ps.setString(3, medecin.getAdresse());
                ps.setString(4, medecin.getCin());
                ps.setString(5, medecin.getTel());
                ps.setString(6, medecin.getSexe().name());
                ps.setString(7, medecin.getLogin());
                ps.setString(8, medecin.getMotDePass());
                ps.setDate(9, Date.valueOf(medecin.getDateNaissance()));

                ps.executeUpdate();

                ResultSet rs = ps.getGeneratedKeys();
                if (!rs.next()) {
                    throw new SQLException("ID utilisateur non généré");
                }

                medecin.setIdUser(rs.getLong(1));
            }


            try (PreparedStatement ps = c.prepareStatement(INSERT_STAFF)) {

                ps.setLong(1, medecin.getIdUser());
                ps.setDouble(2, medecin.getSalaire());
                ps.setDouble(3, medecin.getPrime());
                ps.setDate(4, Date.valueOf(medecin.getDateRecrutement()));


                if (medecin.getSoldeConge() != null) {
                    ps.setInt(5, medecin.getSoldeConge());
                } else {
                    ps.setInt(5, 0);
                }

                ps.executeUpdate();
            }


            try (PreparedStatement ps = c.prepareStatement(INSERT_MEDECIN)) {

                ps.setLong(1, medecin.getIdUser());
                ps.setString(2, medecin.getSpecialite());
                ps.executeUpdate();
            }

            try(PreparedStatement psRole = c.prepareStatement(insertRole)) {
                psRole.setLong(1, medecin.getIdUser());
                psRole.setInt(2, 1);
                psRole.executeUpdate();
            }
            c.commit();

        } catch (Exception e) {
            try {
                if (c != null) c.rollback();
            } catch (SQLException ignored) {
            }
            throw new RuntimeException("Erreur CREATE Medecin", e);
        } finally {
            try {
                if (c != null) c.setAutoCommit(true);
            } catch (SQLException ignored) {
            }
        }
    }



    @Override
    public Optional<Medecin> findById(Long id) {
        return findOne(" WHERE u.idUser = ?", id);
    }

    @Override
    public Optional<Medecin> findByLogin(String login) {
        return findOne(" WHERE u.login = ?", login);
    }

    @Override
    public Optional<Medecin> findByCin(String cin) {
        return findOne(" WHERE u.cin = ?", cin);
    }

    private Optional<Medecin> findOne(String where, Object param) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(SELECT_BASE + where)) {

            ps.setObject(1, param);
            ResultSet rs = ps.executeQuery();

            return rs.next() ? Optional.of(mapMedecin(rs)) : Optional.empty();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur READ Medecin", e);
        }
    }

    @Override
    public List<Medecin> findAll() {
        List<Medecin> list = new ArrayList<>();

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(SELECT_BASE);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapMedecin(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur findAll Medecin", e);
        }

        return list;
    }

    @Override
    public List<Medecin> findAllBySpecialite(String specialite) {
        List<Medecin> list = new ArrayList<>();

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps =
                     c.prepareStatement(SELECT_BASE + " WHERE m.specialite = ?")) {

            ps.setString(1, specialite);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapMedecin(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur findAllBySpecialite", e);
        }

        return list;
    }

    @Override
    public List<Medecin> findAllByNomContaining(String nom) {
        List<Medecin> list = new ArrayList<>();

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps =
                     c.prepareStatement(SELECT_BASE + " WHERE u.nom LIKE ?")) {

            ps.setString(1, "%" + nom + "%");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapMedecin(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur findAllByNomContaining", e);
        }

        return list;
    }


    @Override
    public void update(Medecin m) {

        String sqlUser = """
        UPDATE utilisateur
        SET nom = ?, email = ?, adresse = ?, cin = ?, tel = ?, sexe = ?, login = ?, motDePass = ?
        WHERE idUser = ?
    """;

        String sqlStaff = """
        UPDATE staff
        SET salaire = ?, prime = ?, dateRecrutement = ?, soldeConge = ?
        WHERE idUser = ?
    """;

        String sqlMedecin = """
        UPDATE medecin
        SET specialite = ?
        WHERE idUser = ?
    """;

        try (Connection c = DatabaseConnection.getConnection()) {

            c.setAutoCommit(false);


            try (PreparedStatement ps = c.prepareStatement(sqlUser)) {
                ps.setString(1, m.getNom());
                ps.setString(2, m.getEmail());
                ps.setString(3, m.getAdresse());
                ps.setString(4, m.getCin());
                ps.setString(5, m.getTel());
                ps.setString(6, m.getSexe().name());
                ps.setString(7, m.getLogin());
                ps.setString(8, m.getMotDePass());
                ps.setLong(9, m.getIdUser());
                ps.executeUpdate();
            }


            try (PreparedStatement ps = c.prepareStatement(sqlStaff)) {
                ps.setDouble(1, m.getSalaire());
                ps.setDouble(2, m.getPrime());
                ps.setDate(3, java.sql.Date.valueOf(m.getDateRecrutement()));
                ps.setInt(4, m.getSoldeConge());
                ps.setLong(5, m.getIdUser());
                ps.executeUpdate();
            }


            try (PreparedStatement ps = c.prepareStatement(sqlMedecin)) {
                ps.setString(1, m.getSpecialite());
                ps.setLong(2, m.getIdUser());
                ps.executeUpdate();
            }

            c.commit();

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur update Medecin (transaction annulée)", e);
        }
    }



    @Override
    public void delete(Medecin medecin) {
        deleteById(medecin.getIdUser());
    }


    @Override
    public void deleteById(Long id) {

        String sqlMedecin = "DELETE FROM medecin WHERE idUser = ?";
        String sqlStaff = "DELETE FROM staff WHERE idUser = ?";
        String sqlUser = "DELETE FROM utilisateur WHERE idUser = ?";

        try (Connection con = DatabaseConnection.getConnection()) {

            PreparedStatement ps1 = con.prepareStatement(sqlMedecin);
            ps1.setLong(1, id);
            ps1.executeUpdate();

            PreparedStatement ps2 = con.prepareStatement(sqlStaff);
            ps2.setLong(1, id);
            ps2.executeUpdate();

            PreparedStatement ps3 = con.prepareStatement(sqlUser);
            ps3.setLong(1, id);
            ps3.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }




    private Medecin mapMedecin(ResultSet rs) throws SQLException {
        return new Medecin(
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
                rs.getDate("dateRecrutement") != null
                        ? rs.getDate("dateRecrutement").toLocalDate()
                        : null,
                rs.getInt("soldeConge"),
                rs.getString("specialite")
        );
    }
}

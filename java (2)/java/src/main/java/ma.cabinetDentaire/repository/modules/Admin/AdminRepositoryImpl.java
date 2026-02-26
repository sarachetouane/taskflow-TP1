package ma.cabinetDentaire.repository.modules.Admin;

import ma.cabinetDentaire.conf.DatabaseConnection;
import ma.cabinetDentaire.entities.Admin;
import ma.cabinetDentaire.entities.enums.Sexe;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AdminRepositoryImpl implements AdminRepository {



    private static final String INSERT_UTILISATEUR =
            "INSERT INTO utilisateur(nom, email, adresse, cin, tel, sexe, login, motDePass, lastLoginDate, dateNaissance) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String INSERT_ADMIN =
            "INSERT INTO admin(idUser) VALUES (?)";

    private static final String UPDATE_UTILISATEUR =
            "UPDATE utilisateur SET nom=?, email=?, adresse=?, cin=?, tel=?, sexe=?, login=?, motDePass=?, lastLoginDate=?, dateNaissance=? " +
                    "WHERE idUser=?";

    private static final String SELECT_ADMIN =
            "SELECT u.* FROM admin a JOIN utilisateur u ON a.idUser = u.idUser ";

    private static final String insertRole = """
        INSERT INTO utilisateurrole (idUser, idRole)
        VALUES (?, ?)
    """;


    @Override
    public void create(Admin admin) {
        try (Connection c = DatabaseConnection.getConnection()) {
            c.setAutoCommit(false);

            Long id;

            try (PreparedStatement ps = c.prepareStatement(
                    INSERT_UTILISATEUR, Statement.RETURN_GENERATED_KEYS)) {

                fillUtilisateur(ps, admin, false);
                ps.executeUpdate();

                ResultSet rs = ps.getGeneratedKeys();
                if (!rs.next()) throw new SQLException("ID non généré");

                id = rs.getLong(1);
                admin.setIdUser(id);
            }

            try (PreparedStatement ps = c.prepareStatement(INSERT_ADMIN)) {
                ps.setLong(1, id);
                ps.executeUpdate();
            }
            try(PreparedStatement psRole = c.prepareStatement(insertRole)) {
                psRole.setLong(1, id);
                psRole.setInt(2, 3);
                psRole.executeUpdate();
            }
            c.commit();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur création Admin", e);
        }
    }


    @Override
    public void update(Admin admin) {
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(UPDATE_UTILISATEUR)) {

            fillUtilisateur(ps, admin, true);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur update Admin", e);
        }
    }


    @Override
    public void delete(Admin admin) {
        if (admin != null) deleteById(admin.getIdUser());
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM utilisateur WHERE idUser=?";
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur delete Admin", e);
        }
    }


    @Override
    public Optional<Admin> findById(Long id) {
        return findOne("WHERE u.idUser=?", id);
    }

    @Override
    public Optional<Admin> findByLogin(String login) {
        return findOne("WHERE u.login=?", login);
    }

    @Override
    public Optional<Admin> findByCin(String cin) {
        return findOne("WHERE u.cin=?", cin);
    }

    @Override
    public List<Admin> findAll() {
        return findMany("");
    }

    @Override
    public List<Admin> findAllByNomContaining(String nom) {
        return findMany("WHERE u.nom LIKE ? OR u.email LIKE ?", "%" + nom + "%", "%" + nom + "%");
    }



    private Optional<Admin> findOne(String where, Object... params) {
        String sql = SELECT_ADMIN + where;
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            bind(ps, params);
            ResultSet rs = ps.executeQuery();

            return rs.next() ? Optional.of(mapAdmin(rs)) : Optional.empty();

        } catch (SQLException e) {
            throw new RuntimeException("Erreur find Admin", e);
        }
    }

    private List<Admin> findMany(String where, Object... params) {
        List<Admin> list = new ArrayList<>();
        String sql = SELECT_ADMIN + where;

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            bind(ps, params);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapAdmin(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erreur find Admins", e);
        }
        return list;
    }

    private void bind(PreparedStatement ps, Object... params) throws SQLException {
        for (int i = 0; i < params.length; i++) {
            ps.setObject(i + 1, params[i]);
        }
    }

    private void fillUtilisateur(PreparedStatement ps, Admin a, boolean update) throws SQLException {
        ps.setString(1, a.getNom());
        ps.setString(2, a.getEmail());
        ps.setString(3, a.getAdresse());
        ps.setString(4, a.getCin());
        ps.setString(5, a.getTel());
        ps.setString(6, a.getSexe() != null ? a.getSexe().name() : null);
        ps.setString(7, a.getLogin());
        ps.setString(8, a.getMotDePass());
        ps.setDate(9, a.getLastLoginDate() != null ? Date.valueOf(a.getLastLoginDate()) : null);
        ps.setDate(10, a.getDateNaissance() != null ? Date.valueOf(a.getDateNaissance()) : null);

        if (update) ps.setLong(11, a.getIdUser());
    }

    private Admin mapAdmin(ResultSet rs) throws SQLException {
        Admin a = new Admin();
        a.setIdUser(rs.getLong("idUser"));
        a.setNom(rs.getString("nom"));
        a.setEmail(rs.getString("email"));
        a.setAdresse(rs.getString("adresse"));
        a.setCin(rs.getString("cin"));
        a.setTel(rs.getString("tel"));

        String sexe = rs.getString("sexe");
        a.setSexe(sexe != null ? Sexe.valueOf(sexe) : null);

        a.setLogin(rs.getString("login"));
        a.setMotDePass(rs.getString("motDePass"));

        Date d1 = rs.getDate("lastLoginDate");
        a.setLastLoginDate(d1 != null ? d1.toLocalDate() : null);

        Date d2 = rs.getDate("dateNaissance");
        a.setDateNaissance(d2 != null ? d2.toLocalDate() : null);

        return a;
    }
}

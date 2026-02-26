package ma.cabinetDentaire.repository.modules.Role;


import ma.cabinetDentaire.conf.DatabaseConnection;
import ma.cabinetDentaire.entities.enums.Libelle;

import java.util.ArrayList;
import java.util.List;

import java.sql.*;

public class RoleRepositoryImpl implements RoleRepository {

    // utilisé pour le login
    @Override
    public Libelle findRoleByUserId(Long userId) {

        String sql = """
        SELECT r.libelle
        FROM role r
        JOIN utilisateurrole ur ON r.idRole = ur.idRole
        WHERE ur.idUser = ?
    """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return Libelle.valueOf(rs.getString("libelle"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }


    @Override
    public List<String> findPrivilegesByRoleId(Long roleId) {

        List<String> privileges = new ArrayList<>();

        String sql = """
            SELECT privilege
            FROM role_privileges
            WHERE idRole = ?
        """;

        try (
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setLong(1, roleId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                privileges.add(rs.getString("privilege"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return privileges;
    }




    @Override
    public void addPrivilegeToRole(Long roleId, String privilege) {

        String sql = """
            INSERT INTO role_privileges (idRole, privilege)
            VALUES (?, ?)
        """;

        try (
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setLong(1, roleId);
            ps.setString(2, privilege);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @Override
    public void removePrivilegeFromRole(Long roleId, String privilege) {

        String sql = """
                    DELETE FROM role_privileges
                    WHERE idRole = ? AND privilege = ?
                """;

        try (
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setLong(1, roleId);
            ps.setString(2, privilege);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Long findRoleIdByUserId(Long userId) {

        String sql = """
        SELECT ur.idRole
        FROM utilisateurrole ur
        WHERE ur.idUser = ?
    """;

        try (
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setLong(1, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getLong("idRole");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }


}

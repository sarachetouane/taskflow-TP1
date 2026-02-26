package ma.cabinetDentaire.repository.modules.Notification;

import ma.cabinetDentaire.conf.DatabaseConnection;
import ma.cabinetDentaire.entities.Notification;
import ma.cabinetDentaire.entities.enums.TitreNotif;
import ma.cabinetDentaire.entities.enums.TypeNotif;
import ma.cabinetDentaire.entities.enums.PrioriteNotif;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class NotificationRepositoryImpl implements NotificationRepository {


    private Notification mapToNotification(ResultSet rs) throws SQLException {
        return new Notification(
                rs.getLong("idNotification"),
                TitreNotif.valueOf(rs.getString("titre")),
                rs.getString("message"),
                rs.getDate("date") != null ? rs.getDate("date").toLocalDate() : null,
                rs.getTime("time") != null ? rs.getTime("time").toLocalTime() : null,
                TypeNotif.valueOf(rs.getString("type")),
                PrioriteNotif.valueOf(rs.getString("priorite"))
        );
    }



    @Override
    public List<Notification> findAll() {

        List<Notification> notifications = new ArrayList<>();

        String sql = "SELECT * FROM notification";

        try (
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {
                notifications.add(mapToNotification(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return notifications;
    }

    @Override
    public Optional<Notification> findById(Long id) {

        String sql = "SELECT * FROM notification WHERE idNotification = ?";

        try (
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return Optional.of(mapToNotification(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    public void create(Notification n) {

        String sql = """
            INSERT INTO notification
            (titre, message, date, time, type, priorite)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        try (
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, n.getTitre().name());
            ps.setString(2, n.getMessage());
            ps.setDate(3, n.getDate() != null ? Date.valueOf(n.getDate()) : null);
            ps.setTime(4, n.getTime() != null ? Time.valueOf(n.getTime()) : null);
            ps.setString(5, n.getType().name());
            ps.setString(6, n.getPriorite().name());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Notification n) {

        String sql = """
            UPDATE notification
            SET titre = ?, message = ?, date = ?, time = ?, type = ?, priorite = ?
            WHERE idNotification = ?
        """;

        try (
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, n.getTitre().name());
            ps.setString(2, n.getMessage());
            ps.setDate(3, n.getDate() != null ? Date.valueOf(n.getDate()) : null);
            ps.setTime(4, n.getTime() != null ? Time.valueOf(n.getTime()) : null);
            ps.setString(5, n.getType().name());
            ps.setString(6, n.getPriorite().name());
            ps.setLong(7, n.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Notification n) {
        deleteById(n.getId());
    }

    @Override
    public void deleteById(Long id) {

        String sql = "DELETE FROM notification WHERE idNotification = ?";

        try (
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }



    @Override
    public List<Notification> findByType(Long utilisateurId, TypeNotif type) {
        List<Notification> list = new ArrayList<>();
        String sql = """
            SELECT n.*
            FROM notification n
            JOIN utilisateur_notification un
              ON n.idNotification = un.idNotification
            WHERE un.idUser = ? AND n.type = ?
        """;

        try (
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setLong(1, utilisateurId);
            ps.setString(2, type.name());

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapToNotification(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<Notification> findByTitre(Long utilisateurId, TitreNotif titre) {
        List<Notification> list = new ArrayList<>();
        String sql = """
            SELECT n.*
            FROM notification n
            JOIN utilisateur_notification un
              ON n.idNotification = un.idNotification
            WHERE un.idUser = ? AND n.titre = ?
        """;

        try (
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setLong(1, utilisateurId);
            ps.setString(2, titre.name());

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapToNotification(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<Notification> findByPriorite(Long utilisateurId, PrioriteNotif priorite) {
        List<Notification> list = new ArrayList<>();
        String sql = """
            SELECT n.*
            FROM notification n
            JOIN utilisateur_notification un
              ON n.idNotification = un.idNotification
            WHERE un.idUser = ? AND n.priorite = ?
        """;

        try (
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setLong(1, utilisateurId);
            ps.setString(2, priorite.name());

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapToNotification(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void markAsRead(Long notificationId) {

        String sql = """
            UPDATE utilisateur_notification
            SET etat = 'LUE'
            WHERE idNotification = ?
        """;

        try (
                Connection con = DatabaseConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setLong(1, notificationId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

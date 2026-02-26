package ma.repository;

import ma.entities.classes.AgendaMensuel;
import ma.entities.enums.Mois;
import java.sql.*;
import java.util.*;
import java.util.stream.Collectors;
import static ma.conf.DbConnection.getConnection;

public class AgendaMensuelRepository {

    public List<AgendaMensuel> findAll() {
        List<AgendaMensuel> list = new ArrayList<>();
        String sql = "SELECT * FROM agendamensuel";

        try (Connection conn = getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                String joursStr = rs.getString("joursNonDisponible"); // ex: "1,2,5"
                List<Integer> jours = Arrays.stream(joursStr.split(","))
                        .map(String::trim)
                        .map(Integer::parseInt)
                        .collect(Collectors.toList());

                Mois mois = Mois.valueOf(rs.getString("mois"));
                list.add(new AgendaMensuel(mois, jours));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public boolean save(AgendaMensuel agenda) {
        String sql = "INSERT INTO agendamensuel (mois, joursNonDisponible, id_medecin) VALUES (?, ?, ?)";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, agenda.getMois().name());
            ps.setString(2, agenda.getJoursNonDisponible().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(",")));
            ps.setInt(3, 1); // id médecin pour test

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(AgendaMensuel agenda) {
        String sql = "UPDATE agendamensuel SET joursNonDisponible=? WHERE mois=?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, agenda.getJoursNonDisponible().stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(",")));
            ps.setString(2, agenda.getMois().name());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteEnum(String mois) {
        String sql = "DELETE FROM agendamensuel WHERE mois=?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, mois);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public List<Integer> getJoursNonDisponibles(int idMedecin, String moisName) {
        String sql = "SELECT joursNonDisponible FROM agendamensuel WHERE id_medecin=? AND mois=?";
        List<Integer> jours = new ArrayList<>();
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idMedecin);
            ps.setString(2, moisName);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String joursStr = rs.getString("joursNonDisponible"); // ex: "1,2,5"
                if (joursStr != null && !joursStr.isEmpty()) {
                    jours = Arrays.stream(joursStr.split(","))
                            .map(String::trim)
                            .map(Integer::parseInt) // ⚠️ convertir en Integer
                            .collect(Collectors.toList());
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return jours;
    }

}

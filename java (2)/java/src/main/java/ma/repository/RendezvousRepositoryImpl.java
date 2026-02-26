package ma.repository;

import ma.entities.classes.*;
import ma.repository.common.BaseRepository;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class RendezvousRepositoryImpl extends BaseRepository
        implements RendezvousRepository {


    @Override
    public List<RDV> getRdvTodayFull() {
        List<RDV> list = new ArrayList<>();
        String sql = "SELECT * FROM rdv WHERE date_rdv = ? AND statut <> 'ANNULE'";

        LocalDate today = LocalDate.now();

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(today));
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Patient p = new Patient();
                p.setIdPatient(rs.getLong("id_patient"));

                Medecin m = new Medecin();
                m.setIdMedecin(rs.getLong("id_medecin"));

                RDV rdv = new RDV(
                        rs.getDate("date_rdv").toLocalDate(),
                        rs.getTime("heure").toLocalTime(),
                        rs.getString("note_medecin"),
                        rs.getString("motif"),
                        rs.getString("statut"),
                        m, p
                );
                rdv.setIdRDV(rs.getLong("id_rdv"));

                list.add(rdv);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }


    @Override
    public boolean add(RDV rdv) {
        String sql = """
            INSERT INTO rdv (date_rdv, heure, motif, note_medecin, statut, id_patient, id_medecin)
            VALUES (?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(rdv.getDateRdv()));
            ps.setTime(2, Time.valueOf(rdv.getHeure()));
            ps.setString(3, rdv.getMotif());
            ps.setString(4, rdv.getNoteMedecin());
            ps.setString(5, rdv.getStatut());
            ps.setLong(6, rdv.getPatient().getIdPatient());
            ps.setLong(7, rdv.getMedecin().getIdMedecin());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    @Override
    public List<RDV> getRdvToday() {
        RendezvousRepositoryImpl repo = new RendezvousRepositoryImpl();
        LocalDate today = LocalDate.now();
        // On suppose que tu veux tous les rdv du jour pour tous les médecins
        return repo.findAll().stream()
                .filter(r -> r.getDateRdv().equals(today) && !"ANNULE".equals(r.getStatut()))
                .toList();
    }
    @Override
    public boolean update(RDV rdv) {
        String sql = """
            UPDATE rdv
            SET date_rdv=?, heure=?, motif=?, note_medecin=?, statut=?, id_patient=?, id_medecin=?
            WHERE id_rdv=?
        """;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(rdv.getDateRdv()));
            ps.setTime(2, Time.valueOf(rdv.getHeure()));
            ps.setString(3, rdv.getMotif());
            ps.setString(4, rdv.getNoteMedecin());
            ps.setString(5, rdv.getStatut());
            ps.setLong(6, rdv.getPatient().getIdPatient());
            ps.setLong(7, rdv.getMedecin().getIdMedecin());
            ps.setLong(8, rdv.getIdRDV());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(Long id) {
        try (Connection conn = getConnection();
             PreparedStatement ps =
                     conn.prepareStatement("DELETE FROM rdv WHERE id_rdv=?")) {

            ps.setLong(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean cancel(Long id) {
        try (Connection conn = getConnection();
             PreparedStatement ps =
                     conn.prepareStatement("UPDATE rdv SET statut='ANNULE' WHERE id_rdv=?")) {

            ps.setLong(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public RDV findById(Long id) {
        String sql = "SELECT * FROM rdv WHERE id_rdv=?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Patient p = new Patient();
                p.setIdPatient(rs.getLong("id_patient"));

                Medecin m = new Medecin();
                m.setIdMedecin(rs.getLong("id_medecin"));

                RDV rdv = new RDV(
                        rs.getDate("date_rdv").toLocalDate(),
                        rs.getTime("heure").toLocalTime(),
                        rs.getString("note_medecin"),
                        rs.getString("motif"),
                        rs.getString("statut"),
                        m, p
                );
                rdv.setIdRDV(rs.getLong("id_rdv"));
                return rdv;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<RDV> findAll() {
        return findByStatut(null);
    }

    @Override
    public List<RDV> findA() {
        return List.of();
    }


    @Override
    public List<RDV> findAllcan() {
        return findByStatut("ANNULE");
    }

    private List<RDV> findByStatut(String statut) {
        List<RDV> list = new ArrayList<>();
        String sql = statut == null
                ? "SELECT * FROM rdv"
                : "SELECT * FROM rdv WHERE statut=?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (statut != null) ps.setString(1, statut);

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Patient p = new Patient();
                p.setIdPatient(rs.getLong("id_patient"));

                Medecin m = new Medecin();
                m.setIdMedecin(rs.getLong("id_medecin"));

                RDV rdv = new RDV(
                        rs.getDate("date_rdv").toLocalDate(),
                        rs.getTime("heure").toLocalTime(),
                        rs.getString("note_medecin"),
                        rs.getString("motif"),
                        rs.getString("statut"),
                        m, p
                );
                rdv.setIdRDV(rs.getLong("id_rdv"));
                list.add(rdv);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    @Override
    public int countRdvByMedecinAndDate(Long idMedecin, LocalDate date) {
        String sql = """
        SELECT COUNT(*) 
        FROM rdv 
        WHERE id_medecin = ? 
          AND date_rdv = ?
          AND statut <> 'ANNULE'
    """;

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, idMedecin);
            ps.setDate(2, Date.valueOf(date));

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

}

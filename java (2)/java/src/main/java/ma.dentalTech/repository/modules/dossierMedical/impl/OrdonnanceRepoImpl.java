package ma.dentalTech.repository.modules.dossierMedical.impl;

import ma.dentalTech.configuration.DBConnection;
import ma.dentalTech.entities.dossierMedical.Consultation;
import ma.dentalTech.entities.dossierMedical.DossierMedical;
import ma.dentalTech.entities.dossierMedical.Ordonnance;
import ma.dentalTech.repository.modules.dossierMedical.api.OrdonnanceRepo;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrdonnanceRepoImpl implements OrdonnanceRepo {
    private final Connection connection = DBConnection.getConnection();

    @Override
    public List<Ordonnance> findAll() {
        List<Ordonnance> ordonnances = new ArrayList<>();
        String sql = "SELECT * FROM ordonnance";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) ordonnances.add(mapResultSetToOrdonnance(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return ordonnances;
    }

    @Override
    public Ordonnance findById(Long id) {
        String sql = "SELECT * FROM ordonnance WHERE idOrd = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSetToOrdonnance(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public void create(Ordonnance ordonnance) {
        String sql = "INSERT INTO ordonnance (dateOrd, idDM, idConsultation) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setDate(1, Date.valueOf(ordonnance.getDate()));
            ps.setLong(2, ordonnance.getDossierMedical().getId());
            ps.setLong(3, ordonnance.getConsultation().getId());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) ordonnance.setId(rs.getLong(1));
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void update(Ordonnance ordonnance) {
        String sql = "UPDATE ordonnance SET dateOrd = ?, idDM = ?,idConsultation= ? WHERE idOrd = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(ordonnance.getDate()));
            ps.setLong(2, ordonnance.getDossierMedical().getId());
            ps.setLong(3, ordonnance.getConsultation().getId());
            ps.setLong(4, ordonnance.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(Ordonnance ordonnance) { deleteById(ordonnance.getId()); }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM ordonnance WHERE idOrd = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public List<Ordonnance> findByDossierMedicalId(Long dossierMedicalId) {
        List<Ordonnance> ordonnances = new ArrayList<>();
        String sql = "SELECT * FROM ordonnance WHERE idDM = ? ORDER BY dateOrd DESC";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, dossierMedicalId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) ordonnances.add(mapResultSetToOrdonnance(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return ordonnances;
    }

    @Override
    public List<Ordonnance> findByConsultationId(Long consultationId) {
        List<Ordonnance> ordonnances = new ArrayList<>();
        String sql = "SELECT * FROM ordonnance WHERE idConsultation = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, consultationId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) ordonnances.add(mapResultSetToOrdonnance(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return ordonnances;
    }

    @Override
    public List<Ordonnance> findByDate(LocalDate date) {
        List<Ordonnance> ordonnances = new ArrayList<>();
        String sql = "SELECT * FROM ordonnance WHERE dateOrd = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(date));
            ResultSet rs = ps.executeQuery();
            while (rs.next()) ordonnances.add(mapResultSetToOrdonnance(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return ordonnances;
    }

    private Ordonnance mapResultSetToOrdonnance(ResultSet rs) throws SQLException {
        Ordonnance ordonnance = new Ordonnance();
        ordonnance.setId(rs.getLong("idOrd"));
        ordonnance.setDate(rs.getDate("dateOrd").toLocalDate());

        long dossierId = rs.getLong("idDM");
        if (!rs.wasNull()) {
            ordonnance.setDossierMedical(new DossierMedical());
            ordonnance.getDossierMedical().setId(dossierId);
        }

        long consultationId = rs.getLong("idConsultation");
        if (!rs.wasNull()) {
            ordonnance.setConsultation(new Consultation());
            ordonnance.getConsultation().setId(consultationId);
        }

        return ordonnance;
    }

}
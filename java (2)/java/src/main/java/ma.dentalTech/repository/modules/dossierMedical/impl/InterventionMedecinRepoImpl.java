package ma.dentalTech.repository.modules.dossierMedical.impl;

import ma.dentalTech.configuration.DBConnection;
import ma.dentalTech.entities.dossierMedical.InterventionMedecin;
import ma.dentalTech.repository.modules.dossierMedical.api.InterventionMedecinRepo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InterventionMedecinRepoImpl implements InterventionMedecinRepo {
    private final Connection connection = DBConnection.getConnection();

    @Override
    public List<InterventionMedecin> findAll() {
        List<InterventionMedecin> interventions = new ArrayList<>();
        String sql = "SELECT * FROM interventionmedecin";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) interventions.add(mapResultSetToIntervention(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return interventions;
    }

    @Override
    public InterventionMedecin findById(Long id) {
        String sql = "SELECT * FROM interventionmedecin WHERE idIM = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSetToIntervention(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public void create(InterventionMedecin intervention) {
        String sql = "INSERT INTO interventionmedecin (prixPatient, numDent, idConsultation, idActe) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setDouble(1, intervention.getprixDePatient());
            ps.setInt(2, intervention.getNumDent());
            ps.setLong(3, intervention.getConsultationId());
            ps.setLong(4, intervention.getActeId());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) intervention.setId(rs.getLong(1));
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void update(InterventionMedecin intervention) {
        String sql = "UPDATE interventionmedecin SET prixPatient = ?, numDent = ?, idConsultation = ?, idActe = ? WHERE idIM = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDouble(1, intervention.getprixDePatient());
            ps.setInt(2, intervention.getNumDent());
            ps.setLong(3, intervention.getConsultationId());
            ps.setLong(4, intervention.getActeId());
            ps.setLong(5, intervention.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(InterventionMedecin intervention) { deleteById(intervention.getId()); }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM interventionmedecin WHERE idIM = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public List<InterventionMedecin> findByConsultationId(Long consultationId) {
        List<InterventionMedecin> interventions = new ArrayList<>();
        String sql = "SELECT * FROM interventionmedecin WHERE idConsultation = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, consultationId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) interventions.add(mapResultSetToIntervention(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return interventions;
    }

    @Override
    public List<InterventionMedecin> findByActeId(Long acteId) {
        List<InterventionMedecin> interventions = new ArrayList<>();
        String sql = "SELECT * FROM interventionmedecin WHERE idActe = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, acteId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) interventions.add(mapResultSetToIntervention(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return interventions;
    }

    @Override
    public Double calculateTotalByConsultation(Long consultationId) {
        String sql = "SELECT SUM(prixPatient) FROM interventionmedecin WHERE idConsultation = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, consultationId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) { e.printStackTrace(); }
        return 0.0;
    }

    private InterventionMedecin mapResultSetToIntervention(ResultSet rs) throws SQLException {
        InterventionMedecin intervention = new InterventionMedecin();
        intervention.setIdIM(rs.getLong("idIM"));
        intervention.setprixDePatient(rs.getDouble("prixPatient"));
        intervention.setNumDent(rs.getInt("numDent"));
        intervention.setConsultationId(rs.getLong("idConsultation"));
        intervention.setActeId(rs.getLong("idActe"));
        return intervention;
    }

}
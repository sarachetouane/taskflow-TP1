package ma.dentalTech.repository.modules.dossierMedical.impl;

import ma.dentalTech.configuration.DBConnection;
import ma.dentalTech.entities.dossierMedical.Consultation;
import ma.dentalTech.repository.modules.dossierMedical.api.ConsultationRepo;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ConsultationRepositoryImpl implements ConsultationRepo {
    private final Connection connection = DBConnection.getConnection();

    @Override
    public List<Consultation> findAll() {
        List<Consultation> consultations = new ArrayList<>();
        String sql = "SELECT * FROM consultation";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) consultations.add(mapResultSetToConsultation(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return consultations;
    }

    @Override
    public Consultation findById(Long id) {
        String sql = "SELECT * FROM consultation WHERE idConsultation = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSetToConsultation(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public void create(Consultation consultation) {
        String sql = "INSERT INTO consultation (dateConsultation, statut, observationMedecin, idDM) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setDate(1, Date.valueOf(consultation.getDate()));
            ps.setString(2, consultation.getStatut());
            ps.setString(3, consultation.getObservationMedecin());
            ps.setLong(4, consultation.getDossierMedicalId());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) consultation.setId(rs.getLong(1));
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void update(Consultation consultation) {
        String sql = "UPDATE consultation SET dateConsultation = ?, statut = ?, observationMedecin = ?, idDM = ? WHERE idConsultation = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(consultation.getDate()));
            ps.setString(2, consultation.getStatut());
            ps.setString(3, consultation.getObservationMedecin());
            ps.setLong(4, consultation.getDossierMedicalId());
            ps.setLong(5, consultation.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(Consultation consultation) { deleteById(consultation.getId()); }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM consultation WHERE idConsultation = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public List<Consultation> findByDossierMedicalId(Long dossierMedicalId) {
        List<Consultation> consultations = new ArrayList<>();
        String sql = "SELECT * FROM consultation WHERE idDM = ? ORDER BY dateConsultation DESC";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, dossierMedicalId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) consultations.add(mapResultSetToConsultation(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return consultations;
    }

    @Override
    public List<Consultation> findByDate(LocalDate date) {
        List<Consultation> consultations = new ArrayList<>();
        String sql = "SELECT * FROM consultation WHERE dateConsultation = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(date));
            ResultSet rs = ps.executeQuery();
            while (rs.next()) consultations.add(mapResultSetToConsultation(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return consultations;
    }

    @Override
    public List<Consultation> findByStatut(String statut) {
        List<Consultation> consultations = new ArrayList<>();
        String sql = "SELECT * FROM consultation WHERE statut = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, statut);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) consultations.add(mapResultSetToConsultation(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return consultations;
    }

    private Consultation mapResultSetToConsultation(ResultSet rs) throws SQLException {
        Consultation consultation = new Consultation();
        consultation.setId(rs.getLong("idConsultation"));
        consultation.setDate(rs.getDate("dateConsultation").toLocalDate());
        consultation.setStatut(rs.getString("statut"));
        consultation.setObservationMedecin(rs.getString("observationMedecin"));
        consultation.setDossierMedicalId(rs.getLong("idDM"));
        return consultation;
    }
}
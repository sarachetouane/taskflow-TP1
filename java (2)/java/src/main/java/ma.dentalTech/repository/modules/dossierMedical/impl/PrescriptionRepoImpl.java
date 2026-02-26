package ma.dentalTech.repository.modules.dossierMedical.impl;

import ma.dentalTech.configuration.DBConnection;
import ma.dentalTech.entities.dossierMedical.Prescription;
import ma.dentalTech.repository.modules.dossierMedical.api.PrescriptionRepo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PrescriptionRepoImpl implements PrescriptionRepo{
    private final Connection connection = DBConnection.getConnection();

    @Override
    public List<Prescription> findAll() {
        List<Prescription> prescriptions = new ArrayList<>();
        String sql = "SELECT * FROM prescription";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) prescriptions.add(mapResultSetToPrescription(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return prescriptions;
    }

    @Override
    public Prescription findById(Long id) {
        String sql = "SELECT * FROM prescription WHERE idPrescription = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSetToPrescription(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public void create(Prescription prescription) {
        String sql = "INSERT INTO prescription (quantite, frequence, dureeEnJours, idOrd, idMedicament) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, prescription.getQuantite());
            ps.setString(2, prescription.getFrequence());
            ps.setInt(3, prescription.getDureeEnJours());
            ps.setLong(4, prescription.getOrdonnance().getId());
            ps.setLong(5, prescription.getMedicament().getId());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) prescription.setId(rs.getLong(1));
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void update(Prescription prescription) {
        String sql = "UPDATE prescription SET quantite = ?, frequence = ?, dureeEnJours = ?, idOrd = ?, idMedicament = ? WHERE idPrescription = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, prescription.getQuantite());
            ps.setString(2, prescription.getFrequence());
            ps.setInt(3, prescription.getDureeEnJours());
            ps.setLong(4, prescription.getOrdonnance().getId());
            ps.setLong(5, prescription.getMedicament().getId());
            ps.setLong(6, prescription.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(Prescription prescription) { deleteById(prescription.getId()); }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM prescription WHERE idPrescription = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public List<Prescription> findByOrdonnanceId(Long ordonnanceId) {
        List<Prescription> prescriptions = new ArrayList<>();
        String sql = "SELECT * FROM prescription WHERE idOrd = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, ordonnanceId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) prescriptions.add(mapResultSetToPrescription(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return prescriptions;
    }

    @Override
    public List<Prescription> findByMedicamentId(Long medicamentId) {
        List<Prescription> prescriptions = new ArrayList<>();
        String sql = "SELECT * FROM prescription WHERE idMedicament = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, medicamentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) prescriptions.add(mapResultSetToPrescription(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return prescriptions;
    }

    private Prescription mapResultSetToPrescription(ResultSet rs) throws SQLException {
        Prescription prescription = new Prescription();
        prescription.setId(rs.getLong("idPrescription"));
        prescription.setQuantite(rs.getInt("quantite"));
        prescription.setFrequence(rs.getString("frequence"));
        prescription.setDureeEnJours(rs.getInt("dureeEnJours"));
        // Note: Les objets Ordonnance et Medicament ne sont pas chargés ici
        return prescription;
    }
    @Override
    public void deleteByOrdonnanceId(Long ordonnanceId) {
        String sql = "DELETE FROM prescription WHERE idOrd = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, ordonnanceId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
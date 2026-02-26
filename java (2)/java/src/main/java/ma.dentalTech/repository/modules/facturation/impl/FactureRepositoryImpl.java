package ma.dentalTech.repository.modules.facturation.impl;

import ma.dentalTech.configuration.DBConnection;
import ma.dentalTech.entities.dossierMedical.Facture;
import ma.dentalTech.repository.modules.facturation.api.FactureRepo;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FactureRepositoryImpl implements FactureRepo {
    private final Connection connection = DBConnection.getConnection();

    @Override
    public List<Facture> findAll() {
        List<Facture> factures = new ArrayList<>();
        String sql = "SELECT * FROM facture";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) factures.add(mapResultSetToFacture(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return factures;
    }

    @Override
    public Facture findById(Long id) {
        String sql = "SELECT * FROM facture WHERE idFacture = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSetToFacture(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public void create(Facture facture) {
        String sql = "INSERT INTO facture (totaleFacture, totalePaye, reste, statut, dateFacture, idDM) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setDouble(1, facture.getTotalFacture());
            ps.setDouble(2, facture.getTotalPaye());
            ps.setDouble(3, facture.getReste());
            ps.setString(4, facture.getStatut());
            ps.setTimestamp(5, Timestamp.valueOf(facture.getDateFacture()));
            ps.setLong(6, facture.getDossierMedicalId());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) facture.setId(rs.getLong(1));
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void update(Facture facture) {
        String sql = "UPDATE facture SET totaleFacture = ?, totalePaye = ?, reste = ?, statut = ?, dateFacture = ?, idDM = ? WHERE idFacture = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDouble(1, facture.getTotalFacture());
            ps.setDouble(2, facture.getTotalPaye());
            ps.setDouble(3, facture.getReste());
            ps.setString(4, facture.getStatut());
            ps.setTimestamp(5, Timestamp.valueOf(facture.getDateFacture()));
            ps.setLong(6, facture.getDossierMedicalId());
            ps.setLong(7, facture.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(Facture facture) { deleteById(facture.getId()); }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM facture WHERE idFacture = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public List<Facture> findByDossierMedicalId(Long dossierMedicalId) {
        List<Facture> factures = new ArrayList<>();
        String sql = "SELECT * FROM facture WHERE idDM = ? ORDER BY dateFacture DESC";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, dossierMedicalId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) factures.add(mapResultSetToFacture(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return factures;
    }

    @Override
    public List<Facture> findByStatut(String statut) {
        List<Facture> factures = new ArrayList<>();
        String sql = "SELECT * FROM facture WHERE statut = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, statut);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) factures.add(mapResultSetToFacture(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return factures;
    }

    @Override
    public List<Facture> findByDateFactureBetween(LocalDate start, LocalDate end) {
        List<Facture> factures = new ArrayList<>();
        String sql = "SELECT * FROM facture WHERE DATE(dateFacture) BETWEEN ? AND ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(end));
            ResultSet rs = ps.executeQuery();
            while (rs.next()) factures.add(mapResultSetToFacture(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return factures;
    }

    private Facture mapResultSetToFacture(ResultSet rs) throws SQLException {
        Facture facture = new Facture();
        facture.setId(rs.getLong("idFacture"));
        facture.setTotalFacture(rs.getDouble("totaleFacture"));
        facture.setTotalPaye(rs.getDouble("totalePaye"));
        facture.setReste(rs.getDouble("reste"));
        facture.setStatut(rs.getString("statut"));
        facture.setDateFacture(rs.getTimestamp("dateFacture").toLocalDateTime());
        facture.setDossierMedicalId(rs.getLong("idDM"));
        return facture;
    }
}

package ma.dentalTech.repository.modules.dossierMedical.impl;

import ma.dentalTech.configuration.DBConnection;
import ma.dentalTech.entities.dossierMedical.SituationFinanciere;
import ma.dentalTech.repository.modules.dossierMedical.api.SituationFinanciereRepo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SituationFinanciereRepoImpl implements SituationFinanciereRepo {
    private final Connection connection = DBConnection.getConnection();

    @Override
    public List<SituationFinanciere> findAll() {
        List<SituationFinanciere> situations = new ArrayList<>();
        String sql = "SELECT * FROM situationfinanciere";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) situations.add(mapResultSetToSituationFinanciere(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return situations;
    }

    @Override
    public SituationFinanciere findById(Long id) {
        String sql = "SELECT * FROM situationfinanciere WHERE idSF = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSetToSituationFinanciere(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public void create(SituationFinanciere situation) {
        String sql = "INSERT INTO situationfinanciere (totaleDesActes, totalePaye, credit, statut, enPromo, idDM) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setDouble(1, situation.getTotalDesActes());
            ps.setDouble(2, situation.getTotalPaye());
            ps.setDouble(3, situation.getReste());
            ps.setString(4, situation.getStatut());
            ps.setString(5, situation.getEnvironnement());
            ps.setLong(6, situation.getDossierMedical().getId());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) situation.setId(rs.getLong(1));
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void update(SituationFinanciere situation) {
        String sql = "UPDATE situationfinanciere SET totaleDesActes = ?, totalePaye = ?, credit = ?, statut = ?, enPromo = ?, idDM = ? WHERE idSF = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDouble(1, situation.getTotalDesActes());
            ps.setDouble(2, situation.getTotalPaye());
            ps.setDouble(3, situation.getReste());
            ps.setString(4, situation.getStatut());
            ps.setString(5, situation.getEnvironnement());
            ps.setLong(6, situation.getDossierMedical().getId());
            ps.setLong(7, situation.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(SituationFinanciere situation) { deleteById(situation.getId()); }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM situationfinanciere WHERE idSF = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public SituationFinanciere findByDossierMedicalId(Long dossierMedicalId) {
        String sql = "SELECT * FROM situationfinanciere WHERE idDM = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, dossierMedicalId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSetToSituationFinanciere(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<SituationFinanciere> findByStatut(String statut) {
        List<SituationFinanciere> situations = new ArrayList<>();
        String sql = "SELECT * FROM situationfinanciere WHERE statut = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, statut);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) situations.add(mapResultSetToSituationFinanciere(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return situations;
    }

    private SituationFinanciere mapResultSetToSituationFinanciere(ResultSet rs) throws SQLException {
        SituationFinanciere situation = new SituationFinanciere();
        situation.setId(rs.getLong("idSF"));
        situation.setTotalDesActes(rs.getDouble("totaleDesActes"));
        situation.setTotalPaye(rs.getDouble("totalePaye"));
        situation.setReste(rs.getDouble("credit"));
        situation.setStatut(rs.getString("statut"));
        situation.setEnvironnement(rs.getString("enPromo"));
        // Note: L'objet DossierMedical n'est pas chargé ici
        return situation;
    }
    @Override
    public void updateMontants(Long id, Double totalActes, Double totalPaye, Double credit) {
        String sql = "UPDATE situationfinanciere SET totaleDesActes = ?, totalePaye = ?, credit = ? WHERE idSF = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDouble(1, totalActes);
            ps.setDouble(2, totalPaye);
            ps.setDouble(3, credit);
            ps.setLong(4, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
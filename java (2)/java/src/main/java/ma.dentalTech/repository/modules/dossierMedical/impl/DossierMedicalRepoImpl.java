package ma.dentalTech.repository.modules.dossierMedical.impl;

import ma.dentalTech.configuration.DBConnection;
import ma.dentalTech.entities.dossierMedical.DossierMedical;
import ma.dentalTech.repository.modules.dossierMedical.api.DossierMedicalRepo;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DossierMedicalRepoImpl implements DossierMedicalRepo {

    private final Connection connection = DBConnection.getConnection();

    // ===================== FIND ALL =====================
    @Override
    public List<DossierMedical> findAll() {
        List<DossierMedical> dossiers = new ArrayList<>();
        String sql = "SELECT * FROM dossiermedical";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                dossiers.add(mapResultSetToDossierMedical(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dossiers;
    }

    // ===================== FIND BY ID =====================
    @Override
    public DossierMedical findById(Long id) {
        String sql = "SELECT * FROM dossiermedical WHERE idDM = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapResultSetToDossierMedical(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ===================== SAVE =====================
    @Override
    public void create(DossierMedical dossierMedical) {
        String sql = "INSERT INTO dossiermedical (dateCreation, idPatient) VALUES (?, ?)";

        try (PreparedStatement ps =
                     connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setDate(1, Date.valueOf(dossierMedical.getDateCreation()));
            ps.setLong(2, dossierMedical.getPatientId());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                dossierMedical.setId(rs.getLong(1));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    // ===================== UPDATE =====================
    @Override
    public void update(DossierMedical dossierMedical) {
        String sql = """
                UPDATE dossiermedical
                SET dateCreation = ?, idPatient = ?
                WHERE idDM = ?
                """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(dossierMedical.getDateCreation()));
            ps.setLong(2, dossierMedical.getPatientId());
            ps.setLong(3, dossierMedical.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===================== DELETE BY ID =====================
    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM dossiermedical WHERE idDM = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===================== DELETE ENTITY =====================
    @Override
    public void delete(DossierMedical dossierMedical) {
        if (dossierMedical != null && dossierMedical.getId() != null) {
            deleteById(dossierMedical.getId());
        }
    }

    // ===================== FIND BY PATIENT =====================
    @Override
    public DossierMedical findByPatientId(Long patientId) {
        String sql = "SELECT * FROM dossiermedical WHERE idPatient = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, patientId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapResultSetToDossierMedical(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ===================== FIND BY DATE =====================
    @Override
    public List<DossierMedical> findByDateCreation(LocalDate date) {
        List<DossierMedical> dossiers = new ArrayList<>();
        String sql = "SELECT * FROM dossiermedical WHERE dateCreation = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(date));
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                dossiers.add(mapResultSetToDossierMedical(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return dossiers;
    }

    // ===================== COUNT =====================
    @Override
    public int countDossiers() {
        String sql = "SELECT COUNT(*) FROM dossiermedical";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // ===================== MAPPER =====================
    private DossierMedical mapResultSetToDossierMedical(ResultSet rs) throws SQLException {
        DossierMedical dossier = new DossierMedical();
        dossier.setId(rs.getLong("idDM"));
        dossier.setDateCreation(rs.getDate("dateCreation").toLocalDate());
        dossier.setPatientId(rs.getLong("idPatient"));
        return dossier;
    }
}

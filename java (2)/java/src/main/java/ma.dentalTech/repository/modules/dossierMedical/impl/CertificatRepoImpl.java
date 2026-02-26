package ma.dentalTech.repository.modules.dossierMedical.impl;

import ma.dentalTech.configuration.DBConnection;
import ma.dentalTech.entities.dossierMedical.Certificat;
import ma.dentalTech.repository.modules.dossierMedical.api.CertificatRepo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CertificatRepoImpl implements CertificatRepo {

    private final Connection connection = DBConnection.getConnection();

    // ===================== FIND ALL =====================
    @Override
    public List<Certificat> findAll() {
        List<Certificat> certificats = new ArrayList<>();
        String sql = "SELECT * FROM certificat";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                certificats.add(mapResultSetToCertificat(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return certificats;
    }

    // ===================== FIND BY ID =====================
    @Override
    public Certificat findById(Long id) {
        String sql = "SELECT * FROM certificat WHERE idCertif = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapResultSetToCertificat(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ===================== CREATE =====================
    @Override
    public void create(Certificat certificat) {
        String sql = """
            INSERT INTO certificat
            (dateDebut, dateFin, duree, noteMedecin, idDM, idConsultation)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setDate(1, Date.valueOf(certificat.getDateDebut()));
            ps.setDate(2, Date.valueOf(certificat.getDateFin()));
            ps.setInt(3, certificat.getDuree());
            ps.setString(4, certificat.getNoteMedecin());
            ps.setLong(5, certificat.getDossierMedicalId());
            ps.setLong(6, certificat.getConsultationId());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                certificat.setId(rs.getLong(1));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===================== UPDATE =====================
    @Override
    public void update(Certificat certificat) {
        String sql = """
            UPDATE certificat SET
                dateDebut = ?,
                dateFin = ?,
                duree = ?,
                noteMedecin = ?,
                idDM = ?,
                idConsultation	 = ?
            WHERE idCertif = ?
        """;

        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(certificat.getDateDebut()));
            ps.setDate(2, Date.valueOf(certificat.getDateFin()));
            ps.setInt(3, certificat.getDuree());
            ps.setString(4, certificat.getNoteMedecin());
            ps.setLong(5, certificat.getDossierMedicalId());
            ps.setLong(6, certificat.getConsultationId());
            ps.setLong(7, certificat.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===================== DELETE =====================
    @Override
    public void delete(Certificat certificat) {
        deleteById(certificat.getId());
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM certificat WHERE idCertif = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ===================== FIND BY DOSSIER MEDICAL =====================
    @Override
    public List<Certificat> findByDossierMedicalId(Long dossierMedicalId) {
        List<Certificat> certificats = new ArrayList<>();
        String sql = "SELECT * FROM certificat WHERE idDM = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, dossierMedicalId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                certificats.add(mapResultSetToCertificat(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return certificats;
    }

    // ===================== FIND BY CONSULTATION =====================
    @Override
    public List<Certificat> findByConsultationId(Long consultationId) {
        List<Certificat> certificats = new ArrayList<>();
        String sql = "SELECT * FROM certificat WHERE idConsultation = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, consultationId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                certificats.add(mapResultSetToCertificat(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return certificats;
    }

    // ===================== MAPPING =====================
    private Certificat mapResultSetToCertificat(ResultSet rs) throws SQLException {
        Certificat certificat = new Certificat();

        certificat.setId(rs.getLong("idCertif"));
        certificat.setDateDebut(rs.getDate("dateDebut").toLocalDate());
        certificat.setDateFin(rs.getDate("dateFin").toLocalDate());
        certificat.setDuree(rs.getInt("duree"));
        certificat.setNoteMedecin(rs.getString("noteMedecin"));
        certificat.setDossierMedicalId(rs.getLong("idDM"));
        certificat.setConsultationId(rs.getLong("idConsultation"));

        return certificat;
    }
}

package ma.repository;

import ma.entities.classes.Patient;
import ma.entities.enums.Assurance;
import ma.entities.enums.Sexe;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static ma.conf.DbConnection.getConnection;

public class PatientRepositoryImpl implements PatientRepository {

    private final Connection connection;

    public PatientRepositoryImpl() throws SQLException {
        this.connection = getConnection();
    }

    @Override
    public List<Patient> findAll() {
        List<Patient> list = new ArrayList<>();
        String sql = "SELECT * FROM patient";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapResultSetToPatient(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public void save(Patient p) {
        String sql = "INSERT INTO patient (nom, date_naissance, sexe, adresse, telephone, assurance) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            setPatientPreparedStatement(ps, p);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Patient p) {
        String sql = "UPDATE patient SET nom=?, date_naissance=?, sexe=?, adresse=?, telephone=?, assurance=? WHERE id_patient=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            setPatientPreparedStatement(ps, p);
            ps.setLong(7, p.getIdPatient());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM patient WHERE id_patient=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Patient findById(Long id) {
        Patient p = null;
        String sql = "SELECT * FROM patient WHERE id_patient=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    p = mapResultSetToPatient(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return p;
    }







    // Convertit un ResultSet en Patient
    private Patient mapResultSetToPatient(ResultSet rs) throws SQLException {
        Patient p = new Patient();
        p.setIdPatient(rs.getLong("id_patient"));
        p.setNom(rs.getString("nom"));

        Date sqlDate = rs.getDate("date_naissance");
        if (sqlDate != null) p.setDateDeNaissance(sqlDate.toLocalDate());

        try { p.setSexe(Sexe.valueOf(rs.getString("sexe"))); } catch(Exception e) { p.setSexe(null); }
        p.setAdresse(rs.getString("adresse"));
        p.setTelephone(rs.getString("telephone"));
        try { p.setAssurance(Assurance.valueOf(rs.getString("assurance"))); } catch(Exception e) { p.setAssurance(null); }

        return p;
    }

    // Remplit un PreparedStatement à partir d'un Patient
    private void setPatientPreparedStatement(PreparedStatement ps, Patient p) throws SQLException {
        ps.setString(1, p.getNom());
        if (p.getDateDeNaissance() != null)
            ps.setDate(2, Date.valueOf(p.getDateDeNaissance()));
        else
            ps.setNull(2, Types.DATE);

        ps.setString(3, p.getSexe() != null ? p.getSexe().name() : null);
        ps.setString(4, p.getAdresse());
        ps.setString(5, p.getTelephone());
        ps.setString(6, p.getAssurance() != null ? p.getAssurance().name() : null);
    }
}

package ma.dentalTech.repository.modules.dossierMedical.impl;

import ma.dentalTech.configuration.DBConnection;
import ma.dentalTech.entities.dossierMedical.Medicament;
import ma.dentalTech.repository.modules.dossierMedical.api.MedicamentRepo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicamentRepoImpl implements MedicamentRepo {
    private final Connection connection = DBConnection.getConnection();

    @Override
    public List<Medicament> findAll() {
        List<Medicament> medicaments = new ArrayList<>();
        String sql = "SELECT * FROM medicament";
        try (Statement stmt = connection.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) medicaments.add(mapResultSetToMedicament(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return medicaments;
    }

    @Override
    public Medicament findById(Long id) {
        String sql = "SELECT * FROM medicament WHERE idMedicament = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSetToMedicament(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public void create(Medicament medicament) {
        String sql = "INSERT INTO medicament (nom, laboratoire, typeMed, forme, remboursable, prixUnitaire, description, stock) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, medicament.getNom());
            ps.setString(2, medicament.getLaboratoire());
            ps.setString(3, medicament.getType());
            ps.setString(4, medicament.getForme());
            ps.setBoolean(5, medicament.getRemboursable());
            ps.setDouble(6, medicament.getPrixUnitaire());
            ps.setString(7, medicament.getDescription());
            ps.setInt(8, 0);
            ps.setBoolean(3, medicament.getRemboursable());// stock par défaut
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) medicament.setId(rs.getLong(1));
        } catch (SQLException e) {
            e.printStackTrace();
            if (medicament.getRemboursable() == null) {
                throw new IllegalArgumentException("Le champ remboursable est obligatoire !");
            }

        }
    }

    @Override
    public void update(Medicament medicament) {
        String sql = "UPDATE medicament SET nom = ?, laboratoire = ?, typeMed = ?, forme = ?, remboursable = ?, prixUnitaire = ?, description = ? WHERE idMedicament = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, medicament.getNom());
            ps.setString(2, medicament.getLaboratoire());
            ps.setString(3, medicament.getType());
            ps.setString(4, medicament.getForme());
            ps.setBoolean(5, medicament.getRemboursable());
            ps.setDouble(6, medicament.getPrixUnitaire());
            ps.setString(7, medicament.getDescription());
            ps.setLong(8, medicament.getId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void delete(Medicament medicament) { deleteById(medicament.getId()); }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM medicament WHERE idMedicament = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public List<Medicament> findByNomContaining(String nom) {
        List<Medicament> medicaments = new ArrayList<>();
        String sql = "SELECT * FROM medicament WHERE nom LIKE ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, "%" + nom + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) medicaments.add(mapResultSetToMedicament(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return medicaments;
    }

    @Override
    public List<Medicament> findByType(String type) {
        List<Medicament> medicaments = new ArrayList<>();
        String sql = "SELECT * FROM medicament WHERE typeMed = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, type);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) medicaments.add(mapResultSetToMedicament(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return medicaments;
    }

    @Override
    public List<Medicament> findByForme(String forme) {
        List<Medicament> medicaments = new ArrayList<>();
        String sql = "SELECT * FROM medicament WHERE forme = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, forme);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) medicaments.add(mapResultSetToMedicament(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return medicaments;
    }

    private Medicament mapResultSetToMedicament(ResultSet rs) throws SQLException {
        Medicament medicament = new Medicament();
        medicament.setId(rs.getLong("idMedicament"));
        medicament.setNom(rs.getString("nom"));
        medicament.setLaboratoire(rs.getString("laboratoire"));
        medicament.setType(rs.getString("typeMed"));
        medicament.setForme(rs.getString("forme"));
        medicament.setRemboursable(rs.getBoolean("remboursable"));
        medicament.setPrixUnitaire(rs.getDouble("prixUnitaire"));
        medicament.setDescription(rs.getString("description"));
        return medicament;
    }
    @Override
    public List<Medicament> findByTypeMed(String type) {
        List<Medicament> medicaments = new ArrayList<>();
        String sql = "SELECT * FROM medicament WHERE typeMed = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, type);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) medicaments.add(mapResultSetToMedicament(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return medicaments;
    }

    @Override
    public List<Medicament> findMedicamentsEnRupture() {
        List<Medicament> medicaments = new ArrayList<>();
        String sql = "SELECT * FROM medicament WHERE stock = 0";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) medicaments.add(mapResultSetToMedicament(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return medicaments;
    }

    @Override
    public void updateStock(Long id, Integer quantite) {
        String sql = "UPDATE medicament SET stock = ? WHERE idMedicament = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, quantite);
            ps.setLong(2, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
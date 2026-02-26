package ma.dentalTech.repository.modules.dossierMedical.impl;

import ma.dentalTech.configuration.DBConnection;
import ma.dentalTech.entities.dossierMedical.Acte;
import ma.dentalTech.repository.modules.dossierMedical.api.ActeRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ActeRepositoryImpl implements ActeRepository {

    private final Connection connection = DBConnection.getConnection();

    @Override
    public List<Acte> findAll() {
        List<Acte> actes = new ArrayList<>();
        String sql = "SELECT * FROM acte";

        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                actes.add(mapResultSetToActe(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return actes;
    }

    @Override
    public Acte findById(Long id) {
        if (id == null) return null;

        String sql = "SELECT * FROM acte WHERE idActe = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSetToActe(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void create(Acte acte) {
        String sql = "INSERT INTO acte (libelle, categorie, prixBase) VALUES (?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, acte.getLibelle());
            ps.setString(2, acte.getCategorie());
            ps.setDouble(3, acte.getPrixDeBase());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                acte.setIdActe(rs.getLong(1)); // ✅ CORRECT
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Acte acte) {
        if (acte.getIdActe() == null) return;

        String sql = "UPDATE acte SET libelle = ?, categorie = ?, prixBase = ? WHERE idActe = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, acte.getLibelle());
            ps.setString(2, acte.getCategorie());
            ps.setDouble(3, acte.getPrixDeBase());
            ps.setLong(4, acte.getIdActe()); // ✅ CORRECT
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Acte acte) {
        if (acte != null) {
            deleteById(acte.getIdActe());
        }
    }

    @Override
    public void deleteById(Long id) {
        if (id == null) {
            System.err.println("Suppression annulée : idActe null");
            return;
        }

        String sql = "DELETE FROM acte WHERE idActe = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Acte> findByCategorie(String categorie) {
        List<Acte> actes = new ArrayList<>();
        String sql = "SELECT * FROM acte WHERE categorie = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, categorie);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                actes.add(mapResultSetToActe(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return actes;
    }

    @Override
    public List<Acte> findByLibelleContaining(String libelle) {
        List<Acte> actes = new ArrayList<>();
        String sql = "SELECT * FROM acte WHERE libelle LIKE ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, "%" + libelle + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                actes.add(mapResultSetToActe(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return actes;
    }

    private Acte mapResultSetToActe(ResultSet rs) throws SQLException {
        Acte acte = new Acte();
        acte.setIdActe(rs.getLong("idActe")); // ✅ CORRECT
        acte.setLibelle(rs.getString("libelle"));
        acte.setCategorie(rs.getString("categorie"));
        acte.setPrixDeBase(rs.getDouble("prixBase"));
        return acte;
    }
}

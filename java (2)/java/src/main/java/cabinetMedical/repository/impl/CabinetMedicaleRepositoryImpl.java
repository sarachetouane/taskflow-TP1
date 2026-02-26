package cabinetMedical.repository.impl;

import cabinetMedical.entities.CabinetMedicale;
import cabinetMedical.repository.api.CabinetMedicaleRepository;
import cabinetMedical.conf.DatabaseConnection;

import java.sql.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CabinetMedicaleRepositoryImpl implements CabinetMedicaleRepository {
    
    private Connection connection = DatabaseConnection.getConnection();
    
    @Override
    public CabinetMedicale save(CabinetMedicale cabinet) {
        String sql = "INSERT INTO cabinetmedical (nom, adresse, telephone, email, heureOuverture, " +
                    "heureFermeture, capacitePatients, specialite, actif) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, cabinet.getNom());
            stmt.setString(2, cabinet.getAdresse());
            stmt.setString(3, cabinet.getTelephone());
            stmt.setString(4, cabinet.getEmail());
            stmt.setTime(5, Time.valueOf(cabinet.getHeureOuverture()));
            stmt.setTime(6, Time.valueOf(cabinet.getHeureFermeture()));
            stmt.setInt(7, cabinet.getCapacitePatients());
            stmt.setString(8, cabinet.getSpecialite());
            stmt.setBoolean(9, cabinet.getActif());
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows > 0) {
                ResultSet generatedKeys = stmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    cabinet.setIdCabinet(generatedKeys.getLong(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout du cabinet", e);
        }
        return cabinet;
    }
    
    @Override
    public Optional<CabinetMedicale> findById(Long id) {
        String sql = "SELECT * FROM cabinetmedical WHERE idCabinet = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return Optional.of(mapResultSetToCabinetMedicale(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche du cabinet", e);
        }
        return Optional.empty();
    }
    
    @Override
    public List<CabinetMedicale> findAll() {
        String sql = "SELECT * FROM cabinetmedical ORDER BY nom";
        List<CabinetMedicale> cabinets = new ArrayList<>();
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                cabinets.add(mapResultSetToCabinetMedicale(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des cabinets", e);
        }
        return cabinets;
    }
    
    @Override
    public CabinetMedicale update(CabinetMedicale cabinet) {
        String sql = "UPDATE cabinetmedical SET nom = ?, adresse = ?, telephone = ?, email = ?, " +
                    "heureOuverture = ?, heureFermeture = ?, capacitePatients = ?, " +
                    "specialite = ?, actif = ? WHERE idCabinet = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, cabinet.getNom());
            stmt.setString(2, cabinet.getAdresse());
            stmt.setString(3, cabinet.getTelephone());
            stmt.setString(4, cabinet.getEmail());
            stmt.setTime(5, Time.valueOf(cabinet.getHeureOuverture()));
            stmt.setTime(6, Time.valueOf(cabinet.getHeureFermeture()));
            stmt.setInt(7, cabinet.getCapacitePatients());
            stmt.setString(8, cabinet.getSpecialite());
            stmt.setBoolean(9, cabinet.getActif());
            stmt.setLong(10, cabinet.getIdCabinet());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la mise à jour du cabinet", e);
        }
        return cabinet;
    }
    
    @Override
    public boolean deleteById(Long id) {
        String sql = "DELETE FROM cabinetmedical WHERE idCabinet = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression du cabinet", e);
        }
    }
    
    @Override
    public List<CabinetMedicale> findByNom(String nom) {
        String sql = "SELECT * FROM cabinetmedical WHERE nom LIKE ? ORDER BY nom";
        List<CabinetMedicale> cabinets = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, "%" + nom + "%");
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                cabinets.add(mapResultSetToCabinetMedicale(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par nom", e);
        }
        return cabinets;
    }
    
    @Override
    public List<CabinetMedicale> findBySpecialite(String specialite) {
        String sql = "SELECT * FROM cabinetmedical WHERE specialite = ? ORDER BY nom";
        List<CabinetMedicale> cabinets = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, specialite);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                cabinets.add(mapResultSetToCabinetMedicale(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par spécialité", e);
        }
        return cabinets;
    }
    
    @Override
    public List<CabinetMedicale> findByActif(Boolean actif) {
        String sql = "SELECT * FROM cabinetmedical WHERE actif = ? ORDER BY nom";
        List<CabinetMedicale> cabinets = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBoolean(1, actif);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                cabinets.add(mapResultSetToCabinetMedicale(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par statut actif", e);
        }
        return cabinets;
    }
    
    @Override
    public List<CabinetMedicale> findByVille(String ville) {
        String sql = "SELECT * FROM cabinetmedical WHERE adresse LIKE ? ORDER BY nom";
        List<CabinetMedicale> cabinets = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, "%" + ville + "%");
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                cabinets.add(mapResultSetToCabinetMedicale(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par ville", e);
        }
        return cabinets;
    }
    
    @Override
    public long count() {
        String sql = "SELECT COUNT(*) FROM cabinetmedical";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getLong(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors du comptage des cabinets", e);
        }
        return 0;
    }
    
    @Override
    public long countByActif(Boolean actif) {
        String sql = "SELECT COUNT(*) FROM cabinetmedical WHERE actif = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBoolean(1, actif);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getLong(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors du comptage par statut actif", e);
        }
        return 0;
    }
    
    @Override
    public long countBySpecialite(String specialite) {
        String sql = "SELECT COUNT(*) FROM cabinetmedical WHERE specialite = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, specialite);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getLong(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors du comptage par spécialité", e);
        }
        return 0;
    }
    
    private CabinetMedicale mapResultSetToCabinetMedicale(ResultSet rs) throws SQLException {
        CabinetMedicale cabinet = new CabinetMedicale();
        cabinet.setIdCabinet(rs.getLong("idCabinet"));
        cabinet.setNom(rs.getString("nom"));
        cabinet.setAdresse(rs.getString("adresse"));
        cabinet.setTelephone(rs.getString("telephone"));
        cabinet.setEmail(rs.getString("email"));
        
        Time heureOuverture = rs.getTime("heureOuverture");
        if (heureOuverture != null) {
            cabinet.setHeureOuverture(heureOuverture.toLocalTime());
        }
        
        Time heureFermeture = rs.getTime("heureFermeture");
        if (heureFermeture != null) {
            cabinet.setHeureFermeture(heureFermeture.toLocalTime());
        }
        
        cabinet.setCapacitePatients(rs.getInt("capacitePatients"));
        cabinet.setSpecialite(rs.getString("specialite"));
        cabinet.setActif(rs.getBoolean("actif"));
        
        return cabinet;
    }
}

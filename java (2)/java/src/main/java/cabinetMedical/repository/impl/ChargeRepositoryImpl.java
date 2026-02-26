package cabinetMedical.repository.impl;

import cabinetMedical.entities.Charge;
import cabinetMedical.repository.api.ChargeRepository;
import cabinetMedical.conf.DatabaseConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ChargeRepositoryImpl implements ChargeRepository {
    
    private Connection connection = DatabaseConnection.getConnection();
    
    @Override
    public Charge save(Charge charge) {
        String sql = "INSERT INTO charge (libelle, description, montant, dateCharge, typeCharge, " +
                    "categorie, recurrent, frequenceMois, idCabinet) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, charge.getLibelle());
            stmt.setString(2, charge.getDescription());
            stmt.setBigDecimal(3, charge.getMontant());
            stmt.setDate(4, Date.valueOf(charge.getDateCharge()));
            stmt.setString(5, charge.getTypeCharge());
            stmt.setString(6, charge.getCategorie());
            stmt.setBoolean(7, charge.getRecurrent());
            stmt.setInt(8, charge.getFrequenceMois());
            stmt.setLong(9, charge.getIdCabinet());
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows > 0) {
                ResultSet generatedKeys = stmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    charge.setIdCharge(generatedKeys.getLong(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout de la charge", e);
        }
        return charge;
    }
    
    @Override
    public Optional<Charge> findById(Long id) {
        String sql = "SELECT * FROM charge WHERE idCharge = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return Optional.of(mapResultSetToCharge(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche de la charge", e);
        }
        return Optional.empty();
    }
    
    @Override
    public List<Charge> findAll() {
        String sql = "SELECT * FROM charge ORDER BY dateCharge DESC";
        List<Charge> charges = new ArrayList<>();
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                charges.add(mapResultSetToCharge(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des charges", e);
        }
        return charges;
    }
    
    @Override
    public Charge update(Charge charge) {
        String sql = "UPDATE charge SET libelle = ?, description = ?, montant = ?, dateCharge = ?, " +
                    "typeCharge = ?, categorie = ?, recurrent = ?, frequenceMois = ?, idCabinet = ? " +
                    "WHERE idCharge = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, charge.getLibelle());
            stmt.setString(2, charge.getDescription());
            stmt.setBigDecimal(3, charge.getMontant());
            stmt.setDate(4, Date.valueOf(charge.getDateCharge()));
            stmt.setString(5, charge.getTypeCharge());
            stmt.setString(6, charge.getCategorie());
            stmt.setBoolean(7, charge.getRecurrent());
            stmt.setInt(8, charge.getFrequenceMois());
            stmt.setLong(9, charge.getIdCabinet());
            stmt.setLong(10, charge.getIdCharge());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la mise à jour de la charge", e);
        }
        return charge;
    }
    
    @Override
    public boolean deleteById(Long id) {
        String sql = "DELETE FROM charge WHERE idCharge = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression de la charge", e);
        }
    }
    
    @Override
    public List<Charge> findByIdCabinet(Long idCabinet) {
        String sql = "SELECT * FROM charge WHERE idCabinet = ? ORDER BY dateCharge DESC";
        List<Charge> charges = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, idCabinet);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                charges.add(mapResultSetToCharge(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par cabinet", e);
        }
        return charges;
    }
    
    @Override
    public List<Charge> findByDateRange(LocalDate debut, LocalDate fin) {
        String sql = "SELECT * FROM charge WHERE dateCharge BETWEEN ? AND ? ORDER BY dateCharge DESC";
        List<Charge> charges = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDate(1, Date.valueOf(debut));
            stmt.setDate(2, Date.valueOf(fin));
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                charges.add(mapResultSetToCharge(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par période", e);
        }
        return charges;
    }
    
    @Override
    public List<Charge> findByTypeCharge(String typeCharge) {
        String sql = "SELECT * FROM charge WHERE typeCharge = ? ORDER BY dateCharge DESC";
        List<Charge> charges = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, typeCharge);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                charges.add(mapResultSetToCharge(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par type", e);
        }
        return charges;
    }
    
    @Override
    public List<Charge> findByCategorie(String categorie) {
        String sql = "SELECT * FROM charge WHERE categorie = ? ORDER BY dateCharge DESC";
        List<Charge> charges = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, categorie);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                charges.add(mapResultSetToCharge(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par catégorie", e);
        }
        return charges;
    }
    
    @Override
    public List<Charge> findByRecurrent(Boolean recurrent) {
        String sql = "SELECT * FROM charge WHERE recurrent = ? ORDER BY dateCharge DESC";
        List<Charge> charges = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBoolean(1, recurrent);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                charges.add(mapResultSetToCharge(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par récurrent", e);
        }
        return charges;
    }
    
    @Override
    public List<Charge> findByDateCharge(LocalDate date) {
        String sql = "SELECT * FROM charge WHERE dateCharge = ? ORDER BY libelle";
        List<Charge> charges = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDate(1, Date.valueOf(date));
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                charges.add(mapResultSetToCharge(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par date", e);
        }
        return charges;
    }
    
    @Override
    public BigDecimal sumByDateRange(LocalDate debut, LocalDate fin) {
        String sql = "SELECT COALESCE(SUM(montant), 0) FROM charge WHERE dateCharge BETWEEN ? AND ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDate(1, Date.valueOf(debut));
            stmt.setDate(2, Date.valueOf(fin));
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getBigDecimal(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors du calcul de la somme", e);
        }
        return BigDecimal.ZERO;
    }
    
    @Override
    public BigDecimal sumByIdCabinet(Long idCabinet) {
        String sql = "SELECT COALESCE(SUM(montant), 0) FROM charge WHERE idCabinet = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, idCabinet);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getBigDecimal(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors du calcul de la somme par cabinet", e);
        }
        return BigDecimal.ZERO;
    }
    
    @Override
    public BigDecimal sumByTypeCharge(String typeCharge, LocalDate debut, LocalDate fin) {
        String sql = "SELECT COALESCE(SUM(montant), 0) FROM charge WHERE typeCharge = ? AND dateCharge BETWEEN ? AND ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, typeCharge);
            stmt.setDate(2, Date.valueOf(debut));
            stmt.setDate(3, Date.valueOf(fin));
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getBigDecimal(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors du calcul de la somme par type", e);
        }
        return BigDecimal.ZERO;
    }
    
    @Override
    public long count() {
        String sql = "SELECT COUNT(*) FROM charge";
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getLong(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors du comptage", e);
        }
        return 0;
    }
    
    @Override
    public long countByIdCabinet(Long idCabinet) {
        String sql = "SELECT COUNT(*) FROM charge WHERE idCabinet = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, idCabinet);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getLong(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors du comptage par cabinet", e);
        }
        return 0;
    }
    
    private Charge mapResultSetToCharge(ResultSet rs) throws SQLException {
        Charge charge = new Charge();
        charge.setIdCharge(rs.getLong("idCharge"));
        charge.setLibelle(rs.getString("libelle"));
        charge.setDescription(rs.getString("description"));
        charge.setMontant(rs.getBigDecimal("montant"));
        charge.setDateCharge(rs.getDate("dateCharge").toLocalDate());
        charge.setTypeCharge(rs.getString("typeCharge"));
        charge.setCategorie(rs.getString("categorie"));
        charge.setRecurrent(rs.getBoolean("recurrent"));
        charge.setFrequenceMois(rs.getInt("frequenceMois"));
        charge.setIdCabinet(rs.getLong("idCabinet"));
        
        return charge;
    }
}

package cabinetMedical.repository.impl;

import cabinetMedical.entities.Revenue;
import cabinetMedical.repository.api.RevenueRepository;
import cabinetMedical.conf.DatabaseConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RevenueRepositoryImpl implements RevenueRepository {
    
    private Connection connection = DatabaseConnection.getConnection();
    
    @Override
    public Revenue save(Revenue revenue) {
        String sql = "INSERT INTO revenue (libelle, description, montant, dateRevenue, typeRevenue, " +
                    "source, idPatient, idFacture, idCabinet, paye, datePaiement) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, revenue.getLibelle());
            stmt.setString(2, revenue.getDescription());
            stmt.setBigDecimal(3, revenue.getMontant());
            stmt.setDate(4, Date.valueOf(revenue.getDateRevenue()));
            stmt.setString(5, revenue.getTypeRevenue());
            stmt.setString(6, revenue.getSource());
            
            if (revenue.getIdPatient() != null) {
                stmt.setInt(7, revenue.getIdPatient());
            } else {
                stmt.setNull(7, Types.INTEGER);
            }
            
            if (revenue.getIdFacture() != null) {
                stmt.setLong(8, revenue.getIdFacture());
            } else {
                stmt.setNull(8, Types.BIGINT);
            }
            
            stmt.setLong(9, revenue.getIdCabinet());
            stmt.setBoolean(10, revenue.getPaye());
            
            if (revenue.getDatePaiement() != null) {
                stmt.setDate(11, Date.valueOf(revenue.getDatePaiement()));
            } else {
                stmt.setNull(11, Types.DATE);
            }
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows > 0) {
                ResultSet generatedKeys = stmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    revenue.setIdRevenue(generatedKeys.getLong(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout du revenue", e);
        }
        return revenue;
    }
    
    @Override
    public Optional<Revenue> findById(Long id) {
        String sql = "SELECT * FROM revenue WHERE idRevenue = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return Optional.of(mapResultSetToRevenue(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche du revenue", e);
        }
        return Optional.empty();
    }
    
    @Override
    public List<Revenue> findAll() {
        String sql = "SELECT * FROM revenue ORDER BY dateRevenue DESC";
        List<Revenue> revenues = new ArrayList<>();
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                revenues.add(mapResultSetToRevenue(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des revenues", e);
        }
        return revenues;
    }
    
    @Override
    public Revenue update(Revenue revenue) {
        String sql = "UPDATE revenue SET libelle = ?, description = ?, montant = ?, dateRevenue = ?, " +
                    "typeRevenue = ?, source = ?, idPatient = ?, idFacture = ?, idCabinet = ?, " +
                    "paye = ?, datePaiement = ? WHERE idRevenue = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, revenue.getLibelle());
            stmt.setString(2, revenue.getDescription());
            stmt.setBigDecimal(3, revenue.getMontant());
            stmt.setDate(4, Date.valueOf(revenue.getDateRevenue()));
            stmt.setString(5, revenue.getTypeRevenue());
            stmt.setString(6, revenue.getSource());
            
            if (revenue.getIdPatient() != null) {
                stmt.setInt(7, revenue.getIdPatient());
            } else {
                stmt.setNull(7, Types.INTEGER);
            }
            
            if (revenue.getIdFacture() != null) {
                stmt.setLong(8, revenue.getIdFacture());
            } else {
                stmt.setNull(8, Types.BIGINT);
            }
            
            stmt.setLong(9, revenue.getIdCabinet());
            stmt.setBoolean(10, revenue.getPaye());
            
            if (revenue.getDatePaiement() != null) {
                stmt.setDate(11, Date.valueOf(revenue.getDatePaiement()));
            } else {
                stmt.setNull(11, Types.DATE);
            }
            
            stmt.setLong(12, revenue.getIdRevenue());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la mise à jour du revenue", e);
        }
        return revenue;
    }
    
    @Override
    public boolean deleteById(Long id) {
        String sql = "DELETE FROM revenue WHERE idRevenue = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression du revenue", e);
        }
    }
    
    @Override
    public List<Revenue> findByIdCabinet(Long idCabinet) {
        String sql = "SELECT * FROM revenue WHERE idCabinet = ? ORDER BY dateRevenue DESC";
        List<Revenue> revenues = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, idCabinet);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                revenues.add(mapResultSetToRevenue(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par cabinet", e);
        }
        return revenues;
    }
    
    @Override
    public List<Revenue> findByDateRange(LocalDate debut, LocalDate fin) {
        String sql = "SELECT * FROM revenue WHERE dateRevenue BETWEEN ? AND ? ORDER BY dateRevenue DESC";
        List<Revenue> revenues = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDate(1, Date.valueOf(debut));
            stmt.setDate(2, Date.valueOf(fin));
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                revenues.add(mapResultSetToRevenue(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par période", e);
        }
        return revenues;
    }
    
    @Override
    public List<Revenue> findByTypeRevenue(String typeRevenue) {
        String sql = "SELECT * FROM revenue WHERE typeRevenue = ? ORDER BY dateRevenue DESC";
        List<Revenue> revenues = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, typeRevenue);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                revenues.add(mapResultSetToRevenue(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par type", e);
        }
        return revenues;
    }
    
    @Override
    public List<Revenue> findBySource(String source) {
        String sql = "SELECT * FROM revenue WHERE source = ? ORDER BY dateRevenue DESC";
        List<Revenue> revenues = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, source);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                revenues.add(mapResultSetToRevenue(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par source", e);
        }
        return revenues;
    }
    
    @Override
    public List<Revenue> findByIdPatient(Integer idPatient) {
        String sql = "SELECT * FROM revenue WHERE idPatient = ? ORDER BY dateRevenue DESC";
        List<Revenue> revenues = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, idPatient);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                revenues.add(mapResultSetToRevenue(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par patient", e);
        }
        return revenues;
    }
    
    @Override
    public List<Revenue> findByPaye(Boolean paye) {
        String sql = "SELECT * FROM revenue WHERE paye = ? ORDER BY dateRevenue DESC";
        List<Revenue> revenues = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBoolean(1, paye);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                revenues.add(mapResultSetToRevenue(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par statut paiement", e);
        }
        return revenues;
    }
    
    @Override
    public List<Revenue> findByDateRevenue(LocalDate date) {
        String sql = "SELECT * FROM revenue WHERE dateRevenue = ? ORDER BY libelle";
        List<Revenue> revenues = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDate(1, Date.valueOf(date));
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                revenues.add(mapResultSetToRevenue(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par date", e);
        }
        return revenues;
    }
    
    @Override
    public BigDecimal sumByDateRange(LocalDate debut, LocalDate fin) {
        String sql = "SELECT COALESCE(SUM(montant), 0) FROM revenue WHERE dateRevenue BETWEEN ? AND ?";
        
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
        String sql = "SELECT COALESCE(SUM(montant), 0) FROM revenue WHERE idCabinet = ?";
        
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
    public BigDecimal sumByTypeRevenue(String typeRevenue, LocalDate debut, LocalDate fin) {
        String sql = "SELECT COALESCE(SUM(montant), 0) FROM revenue WHERE typeRevenue = ? AND dateRevenue BETWEEN ? AND ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, typeRevenue);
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
    public BigDecimal sumBySource(String source, LocalDate debut, LocalDate fin) {
        String sql = "SELECT COALESCE(SUM(montant), 0) FROM revenue WHERE source = ? AND dateRevenue BETWEEN ? AND ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, source);
            stmt.setDate(2, Date.valueOf(debut));
            stmt.setDate(3, Date.valueOf(fin));
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getBigDecimal(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors du calcul de la somme par source", e);
        }
        return BigDecimal.ZERO;
    }
    
    @Override
    public long count() {
        String sql = "SELECT COUNT(*) FROM revenue";
        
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
        String sql = "SELECT COUNT(*) FROM revenue WHERE idCabinet = ?";
        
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
    
    @Override
    public long countByPaye(Boolean paye) {
        String sql = "SELECT COUNT(*) FROM revenue WHERE paye = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBoolean(1, paye);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getLong(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors du comptage par statut paiement", e);
        }
        return 0;
    }
    
    private Revenue mapResultSetToRevenue(ResultSet rs) throws SQLException {
        Revenue revenue = new Revenue();
        revenue.setIdRevenue(rs.getLong("idRevenue"));
        revenue.setLibelle(rs.getString("libelle"));
        revenue.setDescription(rs.getString("description"));
        revenue.setMontant(rs.getBigDecimal("montant"));
        revenue.setDateRevenue(rs.getDate("dateRevenue").toLocalDate());
        revenue.setTypeRevenue(rs.getString("typeRevenue"));
        revenue.setSource(rs.getString("source"));
        
        Integer idPatient = rs.getInt("idPatient");
        if (!rs.wasNull()) {
            revenue.setIdPatient(idPatient);
        }
        
        Long idFacture = rs.getLong("idFacture");
        if (!rs.wasNull()) {
            revenue.setIdFacture(idFacture);
        }
        
        revenue.setIdCabinet(rs.getLong("idCabinet"));
        revenue.setPaye(rs.getBoolean("paye"));
        
        Date datePaiement = rs.getDate("datePaiement");
        if (datePaiement != null) {
            revenue.setDatePaiement(datePaiement.toLocalDate());
        }
        
        return revenue;
    }
}

package cabinetMedical.repository.impl;

import cabinetMedical.entities.Statistique;
import cabinetMedical.repository.api.StatistiqueRepository;
import cabinetMedical.conf.DatabaseConnection;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class StatistiqueRepositoryImpl implements StatistiqueRepository {
    
    private Connection connection = DatabaseConnection.getConnection();
    
    @Override
    public Statistique save(Statistique statistique) {
        String sql = "INSERT INTO statistique (periodeDebut, periodeFin, totalRevenues, totalCharges, " +
                    "beneficeNet, nombrePatients, nombreConsultations, nombreActes, " +
                    "revenuMoyenParPatient, idCabinet, typePeriode) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setDate(1, Date.valueOf(statistique.getPeriodeDebut()));
            stmt.setDate(2, Date.valueOf(statistique.getPeriodeFin()));
            stmt.setBigDecimal(3, statistique.getTotalRevenues());
            stmt.setBigDecimal(4, statistique.getTotalCharges());
            stmt.setBigDecimal(5, statistique.getBeneficeNet());
            stmt.setInt(6, statistique.getNombrePatients());
            stmt.setInt(7, statistique.getNombreConsultations());
            stmt.setInt(8, statistique.getNombreActes());
            stmt.setBigDecimal(9, statistique.getRevenuMoyenParPatient());
            stmt.setLong(10, statistique.getIdCabinet());
            stmt.setString(11, statistique.getTypePeriode());
            
            int affectedRows = stmt.executeUpdate();
            if (affectedRows > 0) {
                ResultSet generatedKeys = stmt.getGeneratedKeys();
                if (generatedKeys.next()) {
                    statistique.setIdStatistique(generatedKeys.getLong(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'ajout de la statistique", e);
        }
        return statistique;
    }
    
    @Override
    public Optional<Statistique> findById(Long id) {
        String sql = "SELECT * FROM statistique WHERE idStatistique = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return Optional.of(mapResultSetToStatistique(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche de la statistique", e);
        }
        return Optional.empty();
    }
    
    @Override
    public List<Statistique> findAll() {
        String sql = "SELECT * FROM statistique ORDER BY periodeDebut DESC";
        List<Statistique> statistiques = new ArrayList<>();
        
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                statistiques.add(mapResultSetToStatistique(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la récupération des statistiques", e);
        }
        return statistiques;
    }
    
    @Override
    public Statistique update(Statistique statistique) {
        String sql = "UPDATE statistique SET periodeDebut = ?, periodeFin = ?, totalRevenues = ?, " +
                    "totalCharges = ?, beneficeNet = ?, nombrePatients = ?, nombreConsultations = ?, " +
                    "nombreActes = ?, revenuMoyenParPatient = ?, idCabinet = ?, typePeriode = ? " +
                    "WHERE idStatistique = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDate(1, Date.valueOf(statistique.getPeriodeDebut()));
            stmt.setDate(2, Date.valueOf(statistique.getPeriodeFin()));
            stmt.setBigDecimal(3, statistique.getTotalRevenues());
            stmt.setBigDecimal(4, statistique.getTotalCharges());
            stmt.setBigDecimal(5, statistique.getBeneficeNet());
            stmt.setInt(6, statistique.getNombrePatients());
            stmt.setInt(7, statistique.getNombreConsultations());
            stmt.setInt(8, statistique.getNombreActes());
            stmt.setBigDecimal(9, statistique.getRevenuMoyenParPatient());
            stmt.setLong(10, statistique.getIdCabinet());
            stmt.setString(11, statistique.getTypePeriode());
            stmt.setLong(12, statistique.getIdStatistique());
            
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la mise à jour de la statistique", e);
        }
        return statistique;
    }
    
    @Override
    public boolean deleteById(Long id) {
        String sql = "DELETE FROM statistique WHERE idStatistique = ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, id);
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la suppression de la statistique", e);
        }
    }
    
    @Override
    public List<Statistique> findByIdCabinet(Long idCabinet) {
        String sql = "SELECT * FROM statistique WHERE idCabinet = ? ORDER BY periodeDebut DESC";
        List<Statistique> statistiques = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, idCabinet);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                statistiques.add(mapResultSetToStatistique(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par cabinet", e);
        }
        return statistiques;
    }
    
    @Override
    public List<Statistique> findByDateRange(LocalDate debut, LocalDate fin) {
        String sql = "SELECT * FROM statistique WHERE periodeDebut BETWEEN ? AND ? ORDER BY periodeDebut DESC";
        List<Statistique> statistiques = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDate(1, Date.valueOf(debut));
            stmt.setDate(2, Date.valueOf(fin));
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                statistiques.add(mapResultSetToStatistique(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par période", e);
        }
        return statistiques;
    }
    
    @Override
    public List<Statistique> findByTypePeriode(String typePeriode) {
        String sql = "SELECT * FROM statistique WHERE typePeriode = ? ORDER BY periodeDebut DESC";
        List<Statistique> statistiques = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, typePeriode);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                statistiques.add(mapResultSetToStatistique(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par type période", e);
        }
        return statistiques;
    }
    
    @Override
    public List<Statistique> findByPeriodeDebut(LocalDate debut) {
        String sql = "SELECT * FROM statistique WHERE periodeDebut = ? ORDER BY periodeDebut DESC";
        List<Statistique> statistiques = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDate(1, Date.valueOf(debut));
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                statistiques.add(mapResultSetToStatistique(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par début période", e);
        }
        return statistiques;
    }
    
    @Override
    public List<Statistique> findByPeriodeFin(LocalDate fin) {
        String sql = "SELECT * FROM statistique WHERE periodeFin = ? ORDER BY periodeFin DESC";
        List<Statistique> statistiques = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setDate(1, Date.valueOf(fin));
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                statistiques.add(mapResultSetToStatistique(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche par fin période", e);
        }
        return statistiques;
    }
    
    @Override
    public List<Statistique> findLatestByCabinet(Long idCabinet, int limit) {
        String sql = "SELECT * FROM statistique WHERE idCabinet = ? ORDER BY periodeDebut DESC LIMIT ?";
        List<Statistique> statistiques = new ArrayList<>();
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, idCabinet);
            stmt.setInt(2, limit);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                statistiques.add(mapResultSetToStatistique(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de la recherche des dernières statistiques", e);
        }
        return statistiques;
    }
    
    @Override
    public BigDecimal sumTotalRevenuesByIdCabinet(Long idCabinet, LocalDate debut, LocalDate fin) {
        String sql = "SELECT COALESCE(SUM(totalRevenues), 0) FROM statistique WHERE idCabinet = ? AND periodeDebut BETWEEN ? AND ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, idCabinet);
            stmt.setDate(2, Date.valueOf(debut));
            stmt.setDate(3, Date.valueOf(fin));
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getBigDecimal(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors du calcul de la somme des revenus", e);
        }
        return BigDecimal.ZERO;
    }
    
    @Override
    public BigDecimal sumTotalChargesByIdCabinet(Long idCabinet, LocalDate debut, LocalDate fin) {
        String sql = "SELECT COALESCE(SUM(totalCharges), 0) FROM statistique WHERE idCabinet = ? AND periodeDebut BETWEEN ? AND ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, idCabinet);
            stmt.setDate(2, Date.valueOf(debut));
            stmt.setDate(3, Date.valueOf(fin));
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getBigDecimal(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors du calcul de la somme des charges", e);
        }
        return BigDecimal.ZERO;
    }
    
    @Override
    public BigDecimal sumBeneficeNetByIdCabinet(Long idCabinet, LocalDate debut, LocalDate fin) {
        String sql = "SELECT COALESCE(SUM(beneficeNet), 0) FROM statistique WHERE idCabinet = ? AND periodeDebut BETWEEN ? AND ?";
        
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setLong(1, idCabinet);
            stmt.setDate(2, Date.valueOf(debut));
            stmt.setDate(3, Date.valueOf(fin));
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getBigDecimal(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors du calcul de la somme des bénéfices", e);
        }
        return BigDecimal.ZERO;
    }
    
    @Override
    public long count() {
        String sql = "SELECT COUNT(*) FROM statistique";
        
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
        String sql = "SELECT COUNT(*) FROM statistique WHERE idCabinet = ?";
        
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
    
    private Statistique mapResultSetToStatistique(ResultSet rs) throws SQLException {
        Statistique statistique = new Statistique();
        statistique.setIdStatistique(rs.getLong("idStatistique"));
        statistique.setPeriodeDebut(rs.getDate("periodeDebut").toLocalDate());
        statistique.setPeriodeFin(rs.getDate("periodeFin").toLocalDate());
        statistique.setTotalRevenues(rs.getBigDecimal("totalRevenues"));
        statistique.setTotalCharges(rs.getBigDecimal("totalCharges"));
        statistique.setBeneficeNet(rs.getBigDecimal("beneficeNet"));
        statistique.setNombrePatients(rs.getInt("nombrePatients"));
        statistique.setNombreConsultations(rs.getInt("nombreConsultations"));
        statistique.setNombreActes(rs.getInt("nombreActes"));
        statistique.setRevenuMoyenParPatient(rs.getBigDecimal("revenuMoyenParPatient"));
        statistique.setIdCabinet(rs.getLong("idCabinet"));
        statistique.setTypePeriode(rs.getString("typePeriode"));
        
        return statistique;
    }
}

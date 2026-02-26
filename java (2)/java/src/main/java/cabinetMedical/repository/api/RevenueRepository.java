package cabinetMedical.repository.api;

import cabinetMedical.entities.Revenue;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RevenueRepository {
    
    // CRUD operations
    Revenue save(Revenue revenue);
    Optional<Revenue> findById(Long id);
    List<Revenue> findAll();
    Revenue update(Revenue revenue);
    boolean deleteById(Long id);
    
    // Custom queries
    List<Revenue> findByIdCabinet(Long idCabinet);
    List<Revenue> findByDateRange(LocalDate debut, LocalDate fin);
    List<Revenue> findByTypeRevenue(String typeRevenue);
    List<Revenue> findBySource(String source);
    List<Revenue> findByIdPatient(Integer idPatient);
    List<Revenue> findByPaye(Boolean paye);
    List<Revenue> findByDateRevenue(LocalDate date);
    
    // Statistics
    BigDecimal sumByDateRange(LocalDate debut, LocalDate fin);
    BigDecimal sumByIdCabinet(Long idCabinet);
    BigDecimal sumByTypeRevenue(String typeRevenue, LocalDate debut, LocalDate fin);
    BigDecimal sumBySource(String source, LocalDate debut, LocalDate fin);
    long count();
    long countByIdCabinet(Long idCabinet);
    long countByPaye(Boolean paye);
}

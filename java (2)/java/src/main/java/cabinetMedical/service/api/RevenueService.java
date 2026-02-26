package cabinetMedical.service.api;

import cabinetMedical.entities.Revenue;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RevenueService {
    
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
    
    // Business operations
    BigDecimal calculateTotalRevenues(Long idCabinet, LocalDate debut, LocalDate fin);
    BigDecimal calculateTotalRevenuesByType(String typeRevenue, Long idCabinet, LocalDate debut, LocalDate fin);
    BigDecimal calculateTotalRevenuesBySource(String source, Long idCabinet, LocalDate debut, LocalDate fin);
    List<Revenue> findUnpaidRevenues(Long idCabinet);
    Revenue markAsPaid(Long idRevenue, LocalDate datePaiement);
    BigDecimal calculateOutstandingAmount(Long idCabinet);
    List<Revenue> generateMonthlyRevenues(Long idCabinet, int year, int month);
}

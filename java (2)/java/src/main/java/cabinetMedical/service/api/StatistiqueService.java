package cabinetMedical.service.api;

import cabinetMedical.entities.Statistique;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface StatistiqueService {
    
    // CRUD operations
    Statistique save(Statistique statistique);
    Optional<Statistique> findById(Long id);
    List<Statistique> findAll();
    Statistique update(Statistique statistique);
    boolean deleteById(Long id);
    
    // Custom queries
    List<Statistique> findByIdCabinet(Long idCabinet);
    List<Statistique> findByDateRange(LocalDate debut, LocalDate fin);
    List<Statistique> findByTypePeriode(String typePeriode);
    List<Statistique> findByPeriodeDebut(LocalDate debut);
    List<Statistique> findByPeriodeFin(LocalDate fin);
    List<Statistique> findLatestByCabinet(Long idCabinet, int limit);
    
    // Business operations
    Statistique generateDailyStatistiques(Long idCabinet, LocalDate date);
    Statistique generateMonthlyStatistiques(Long idCabinet, int year, int month);
    Statistique generateYearlyStatistiques(Long idCabinet, int year);
    BigDecimal calculateGrowthRate(Long idCabinet, String typePeriode, LocalDate debut1, LocalDate fin1, LocalDate debut2, LocalDate fin2);
    BigDecimal calculateAverageRevenuePerPatient(Long idCabinet, LocalDate debut, LocalDate fin);
    List<Statistique> generateStatistiquesForPeriod(Long idCabinet, LocalDate debut, LocalDate fin, String typePeriode);
    Statistique calculateCurrentMonthStatistiques(Long idCabinet);
    Statistique calculateCurrentYearStatistiques(Long idCabinet);
    boolean hasStatistiquesForPeriod(Long idCabinet, LocalDate debut, LocalDate fin);
}

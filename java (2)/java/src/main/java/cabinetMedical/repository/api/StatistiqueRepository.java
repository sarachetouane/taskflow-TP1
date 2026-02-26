package cabinetMedical.repository.api;

import cabinetMedical.entities.Statistique;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface StatistiqueRepository {
    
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
    
    // Statistics
    BigDecimal sumTotalRevenuesByIdCabinet(Long idCabinet, LocalDate debut, LocalDate fin);
    BigDecimal sumTotalChargesByIdCabinet(Long idCabinet, LocalDate debut, LocalDate fin);
    BigDecimal sumBeneficeNetByIdCabinet(Long idCabinet, LocalDate debut, LocalDate fin);
    long count();
    long countByIdCabinet(Long idCabinet);
}

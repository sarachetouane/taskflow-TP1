package cabinetMedical.repository.api;

import cabinetMedical.entities.Charge;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ChargeRepository {
    
    // CRUD operations
    Charge save(Charge charge);
    Optional<Charge> findById(Long id);
    List<Charge> findAll();
    Charge update(Charge charge);
    boolean deleteById(Long id);
    
    // Custom queries
    List<Charge> findByIdCabinet(Long idCabinet);
    List<Charge> findByDateRange(LocalDate debut, LocalDate fin);
    List<Charge> findByTypeCharge(String typeCharge);
    List<Charge> findByCategorie(String categorie);
    List<Charge> findByRecurrent(Boolean recurrent);
    List<Charge> findByDateCharge(LocalDate date);
    
    // Statistics
    BigDecimal sumByDateRange(LocalDate debut, LocalDate fin);
    BigDecimal sumByIdCabinet(Long idCabinet);
    BigDecimal sumByTypeCharge(String typeCharge, LocalDate debut, LocalDate fin);
    long count();
    long countByIdCabinet(Long idCabinet);
}

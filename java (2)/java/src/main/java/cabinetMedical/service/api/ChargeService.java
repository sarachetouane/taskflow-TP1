package cabinetMedical.service.api;

import cabinetMedical.entities.Charge;
import cabinetMedical.entities.CabinetMedicale;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ChargeService {
    
    // CRUD operations
    Charge save(Charge charge);
    Optional<Charge> findById(Long id);
    List<Charge> findAll();
    Charge update(Charge charge);
    boolean deleteById(Long id);
    
    // Cabinet operations
    List<CabinetMedicale> findAllCabinets();
    
    // Custom queries
    List<Charge> findByIdCabinet(Long idCabinet);
    List<Charge> findByDateRange(LocalDate debut, LocalDate fin);
    List<Charge> findByTypeCharge(String typeCharge);
    List<Charge> findByCategorie(String categorie);
    List<Charge> findByRecurrent(Boolean recurrent);
    List<Charge> findByDateCharge(LocalDate date);
    
    // Business operations
    BigDecimal calculateTotalCharges(Long idCabinet, LocalDate debut, LocalDate fin);
    BigDecimal calculateTotalChargesByType(String typeCharge, Long idCabinet, LocalDate debut, LocalDate fin);
    List<Charge> findRecurringCharges(Long idCabinet);
    Charge createRecurringCharge(Charge charge, int frequenceMois);
    boolean hasRecurringCharges(Long idCabinet);
    BigDecimal calculateMonthlyAverage(Long idCabinet);
}

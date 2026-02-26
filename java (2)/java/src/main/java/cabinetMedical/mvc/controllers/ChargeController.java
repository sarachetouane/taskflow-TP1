package cabinetMedical.mvc.controllers;

import cabinetMedical.entities.Charge;
import cabinetMedical.service.api.ChargeService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class ChargeController {
    
    private final ChargeService chargeService;
    
    public ChargeController(ChargeService chargeService) {
        this.chargeService = chargeService;
    }
    
    // CRUD operations
    public Charge createCharge(Charge charge) {
        return chargeService.save(charge);
    }
    
    public Charge updateCharge(Charge charge) {
        return chargeService.update(charge);
    }
    
    public boolean deleteCharge(Long id) {
        return chargeService.deleteById(id);
    }
    
    public Charge findChargeById(Long id) {
        return chargeService.findById(id).orElse(null);
    }
    
    public List<Charge> getAllCharges() {
        return chargeService.findAll();
    }
    
    // Custom operations
    public List<Charge> findChargesByCabinet(Long idCabinet) {
        return chargeService.findByIdCabinet(idCabinet);
    }
    
    public List<Charge> findChargesByDateRange(LocalDate debut, LocalDate fin) {
        return chargeService.findByDateRange(debut, fin);
    }
    
    public List<Charge> findChargesByCategorie(String categorie) {
        return chargeService.findByCategorie(categorie);
    }
    
    // Business operations
    public BigDecimal calculateTotalCharges(Long idCabinet, LocalDate debut, LocalDate fin) {
        return chargeService.calculateTotalCharges(idCabinet, debut, fin);
    }
    
    public BigDecimal calculateTotalChargesByType(String typeCharge, Long idCabinet, LocalDate debut, LocalDate fin) {
        return chargeService.calculateTotalChargesByType(typeCharge, idCabinet, debut, fin);
    }
    
    public List<Charge> findRecurringCharges(Long idCabinet) {
        return chargeService.findRecurringCharges(idCabinet);
    }
    
    public Charge createRecurringCharge(Charge charge, int frequenceMois) {
        return chargeService.createRecurringCharge(charge, frequenceMois);
    }
    
    public boolean hasRecurringCharges(Long idCabinet) {
        return chargeService.hasRecurringCharges(idCabinet);
    }
    
    public List<cabinetMedical.entities.CabinetMedicale> getAllCabinets() {
        return chargeService.findAllCabinets();
    }
}

package cabinetMedical.mvc.controllers;

import cabinetMedical.entities.Revenue;
import cabinetMedical.entities.CabinetMedicale;
import cabinetMedical.service.api.RevenueService;
import cabinetMedical.service.api.CabinetMedicaleService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class RevenueController {
    
    private final RevenueService revenueService;
    private final CabinetMedicaleService cabinetService;
    
    public RevenueController(RevenueService revenueService) {
        this.revenueService = revenueService;
        this.cabinetService = new cabinetMedical.service.impl.CabinetMedicaleServiceImpl();
    }
    
    // CRUD operations
    public Revenue createRevenue(Revenue revenue) {
        return revenueService.save(revenue);
    }
    
    public Revenue updateRevenue(Revenue revenue) {
        return revenueService.update(revenue);
    }
    
    public boolean deleteRevenue(Long id) {
        return revenueService.deleteById(id);
    }
    
    public Revenue findRevenueById(Long id) {
        return revenueService.findById(id).orElse(null);
    }
    
    public List<Revenue> getAllRevenues() {
        return revenueService.findAll();
    }
    
    public List<CabinetMedicale> getAllCabinets() {
        return cabinetService.findAll();
    }
    
    // Custom operations
    public List<Revenue> findRevenuesByCabinet(Long idCabinet) {
        return revenueService.findByIdCabinet(idCabinet);
    }
    
    public List<Revenue> findRevenuesByDateRange(LocalDate debut, LocalDate fin) {
        return revenueService.findByDateRange(debut, fin);
    }
    
    public List<Revenue> findRevenuesByType(String typeRevenue) {
        return revenueService.findByTypeRevenue(typeRevenue);
    }
    
    public List<Revenue> findRevenuesBySource(String source) {
        return revenueService.findBySource(source);
    }
    
    public List<Revenue> findRevenuesByPatient(Integer idPatient) {
        return revenueService.findByIdPatient(idPatient);
    }
    
    public List<Revenue> findUnpaidRevenues(Long idCabinet) {
        return revenueService.findUnpaidRevenues(idCabinet);
    }
    
    public Revenue markRevenueAsPaid(Long idRevenue, LocalDate datePaiement) {
        return revenueService.markAsPaid(idRevenue, datePaiement);
    }
    
    // Business operations
    public BigDecimal calculateTotalRevenues(Long idCabinet, LocalDate debut, LocalDate fin) {
        return revenueService.calculateTotalRevenues(idCabinet, debut, fin);
    }
    
    public BigDecimal calculateTotalRevenuesByType(String typeRevenue, Long idCabinet, LocalDate debut, LocalDate fin) {
        return revenueService.calculateTotalRevenuesByType(typeRevenue, idCabinet, debut, fin);
    }
    
    public BigDecimal calculateTotalRevenuesBySource(String source, Long idCabinet, LocalDate debut, LocalDate fin) {
        return revenueService.calculateTotalRevenuesBySource(source, idCabinet, debut, fin);
    }
    
    public BigDecimal calculateOutstandingAmount(Long idCabinet) {
        return revenueService.calculateOutstandingAmount(idCabinet);
    }
    
    public List<Revenue> generateMonthlyRevenues(Long idCabinet, int year, int month) {
        return revenueService.generateMonthlyRevenues(idCabinet, year, month);
    }
}

package cabinetMedical.mvc.controllers;

import cabinetMedical.entities.Statistique;
import cabinetMedical.entities.CabinetMedicale;
import cabinetMedical.service.api.StatistiqueService;
import cabinetMedical.service.api.CabinetMedicaleService;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class StatistiqueController {
    
    private final StatistiqueService statistiqueService;
    private final CabinetMedicaleService cabinetService;
    
    public StatistiqueController(StatistiqueService statistiqueService) {
        this.statistiqueService = statistiqueService;
        this.cabinetService = new cabinetMedical.service.impl.CabinetMedicaleServiceImpl();
    }
    
    // CRUD operations
    public Statistique createStatistique(Statistique statistique) {
        return statistiqueService.save(statistique);
    }
    
    public Statistique updateStatistique(Statistique statistique) {
        return statistiqueService.update(statistique);
    }
    
    public boolean deleteStatistique(Long id) {
        return statistiqueService.deleteById(id);
    }
    
    public Statistique findStatistiqueById(Long id) {
        return statistiqueService.findById(id).orElse(null);
    }
    
    public List<Statistique> getAllStatistiques() {
        return statistiqueService.findAll();
    }
    
    public List<CabinetMedicale> getAllCabinets() {
        return cabinetService.findAll();
    }
    
    // Custom operations
    public List<Statistique> findStatistiquesByCabinet(Long idCabinet) {
        return statistiqueService.findByIdCabinet(idCabinet);
    }
    
    public List<Statistique> findStatistiquesByDateRange(LocalDate debut, LocalDate fin) {
        return statistiqueService.findByDateRange(debut, fin);
    }
    
    public List<Statistique> findStatistiquesByTypePeriode(String typePeriode) {
        return statistiqueService.findByTypePeriode(typePeriode);
    }
    
    public List<Statistique> findLatestStatistiquesByCabinet(Long idCabinet, int limit) {
        return statistiqueService.findLatestByCabinet(idCabinet, limit);
    }
    
    // Business operations
    public Statistique generateDailyStatistiques(Long idCabinet, LocalDate date) {
        return statistiqueService.generateDailyStatistiques(idCabinet, date);
    }
    
    public Statistique generateMonthlyStatistiques(Long idCabinet, int year, int month) {
        return statistiqueService.generateMonthlyStatistiques(idCabinet, year, month);
    }
    
    public Statistique generateYearlyStatistiques(Long idCabinet, int year) {
        return statistiqueService.generateYearlyStatistiques(idCabinet, year);
    }
    
    public BigDecimal calculateGrowthRate(Long idCabinet, String typePeriode, LocalDate debut1, LocalDate fin1, LocalDate debut2, LocalDate fin2) {
        return statistiqueService.calculateGrowthRate(idCabinet, typePeriode, debut1, fin1, debut2, fin2);
    }
    
    public BigDecimal calculateAverageRevenuePerPatient(Long idCabinet, LocalDate debut, LocalDate fin) {
        return statistiqueService.calculateAverageRevenuePerPatient(idCabinet, debut, fin);
    }
    
    public List<Statistique> generateStatistiquesForPeriod(Long idCabinet, LocalDate debut, LocalDate fin, String typePeriode) {
        return statistiqueService.generateStatistiquesForPeriod(idCabinet, debut, fin, typePeriode);
    }
    
    public Statistique calculateCurrentMonthStatistiques(Long idCabinet) {
        return statistiqueService.calculateCurrentMonthStatistiques(idCabinet);
    }
    
    public Statistique calculateCurrentYearStatistiques(Long idCabinet) {
        return statistiqueService.calculateCurrentYearStatistiques(idCabinet);
    }
    
    public boolean hasStatistiquesForPeriod(Long idCabinet, LocalDate debut, LocalDate fin) {
        return statistiqueService.hasStatistiquesForPeriod(idCabinet, debut, fin);
    }
}

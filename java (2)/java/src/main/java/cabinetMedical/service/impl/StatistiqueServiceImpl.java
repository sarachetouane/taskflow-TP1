package cabinetMedical.service.impl;

import cabinetMedical.entities.Statistique;
import cabinetMedical.repository.api.StatistiqueRepository;
import cabinetMedical.service.api.StatistiqueService;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

public class StatistiqueServiceImpl implements StatistiqueService {
    
    private final StatistiqueRepository statistiqueRepository;
    
    public StatistiqueServiceImpl() {
        this.statistiqueRepository = new cabinetMedical.repository.impl.StatistiqueRepositoryImpl();
    }
    
    @Override
    public Statistique save(Statistique statistique) {
        return statistiqueRepository.save(statistique);
    }
    
    @Override
    public Optional<Statistique> findById(Long id) {
        return statistiqueRepository.findById(id);
    }
    
    @Override
    public List<Statistique> findAll() {
        return statistiqueRepository.findAll();
    }
    
    @Override
    public Statistique update(Statistique statistique) {
        return statistiqueRepository.update(statistique);
    }
    
    @Override
    public boolean deleteById(Long id) {
        return statistiqueRepository.deleteById(id);
    }
    
    @Override
    public List<Statistique> findByIdCabinet(Long idCabinet) {
        return statistiqueRepository.findByIdCabinet(idCabinet);
    }
    
    @Override
    public List<Statistique> findByDateRange(LocalDate debut, LocalDate fin) {
        return statistiqueRepository.findByDateRange(debut, fin);
    }
    
    @Override
    public List<Statistique> findByTypePeriode(String typePeriode) {
        return statistiqueRepository.findByTypePeriode(typePeriode);
    }
    
    @Override
    public List<Statistique> findByPeriodeDebut(LocalDate debut) {
        return statistiqueRepository.findByPeriodeDebut(debut);
    }
    
    @Override
    public List<Statistique> findByPeriodeFin(LocalDate fin) {
        return statistiqueRepository.findByPeriodeFin(fin);
    }
    
    @Override
    public List<Statistique> findLatestByCabinet(Long idCabinet, int limit) {
        return statistiqueRepository.findLatestByCabinet(idCabinet, limit);
    }
    
    @Override
    public Statistique generateDailyStatistiques(Long idCabinet, LocalDate date) {
        Statistique statistique = new Statistique();
        statistique.setPeriodeDebut(date);
        statistique.setPeriodeFin(date);
        statistique.setIdCabinet(idCabinet);
        statistique.setTypePeriode("JOUR");
        
        // Ici vous pourriez ajouter la logique pour calculer les statistiques quotidiennes
        // en utilisant les services de charge et revenue
        
        return statistiqueRepository.save(statistique);
    }
    
    @Override
    public Statistique generateMonthlyStatistiques(Long idCabinet, int year, int month) {
        LocalDate debut = LocalDate.of(year, month, 1);
        LocalDate fin = debut.withDayOfMonth(debut.lengthOfMonth());
        
        Statistique statistique = new Statistique();
        statistique.setPeriodeDebut(debut);
        statistique.setPeriodeFin(fin);
        statistique.setIdCabinet(idCabinet);
        statistique.setTypePeriode("MOIS");
        
        // Logique de calcul des statistiques mensuelles
        // à implémenter selon vos besoins métier
        
        return statistiqueRepository.save(statistique);
    }
    
    @Override
    public Statistique generateYearlyStatistiques(Long idCabinet, int year) {
        LocalDate debut = LocalDate.of(year, 1, 1);
        LocalDate fin = LocalDate.of(year, 12, 31);
        
        Statistique statistique = new Statistique();
        statistique.setPeriodeDebut(debut);
        statistique.setPeriodeFin(fin);
        statistique.setIdCabinet(idCabinet);
        statistique.setTypePeriode("ANNEE");
        
        // Logique de calcul des statistiques annuelles
        // à implémenter selon vos besoins métier
        
        return statistiqueRepository.save(statistique);
    }
    
    @Override
    public BigDecimal calculateGrowthRate(Long idCabinet, String typePeriode, LocalDate debut1, LocalDate fin1, LocalDate debut2, LocalDate fin2) {
        BigDecimal valeur1 = statistiqueRepository.sumTotalRevenuesByIdCabinet(idCabinet, debut1, fin1);
        BigDecimal valeur2 = statistiqueRepository.sumTotalRevenuesByIdCabinet(idCabinet, debut2, fin2);
        
        if (valeur1.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        
        return valeur2.subtract(valeur1)
                .divide(valeur1, 4, RoundingMode.HALF_UP)
                .multiply(BigDecimal.valueOf(100));
    }
    
    @Override
    public BigDecimal calculateAverageRevenuePerPatient(Long idCabinet, LocalDate debut, LocalDate fin) {
        BigDecimal totalRevenus = statistiqueRepository.sumTotalRevenuesByIdCabinet(idCabinet, debut, fin);
        List<Statistique> stats = statistiqueRepository.findByDateRange(debut, fin);
        
        long totalPatients = stats.stream()
                .mapToLong(s -> s.getNombrePatients() != null ? s.getNombrePatients() : 0L)
                .sum();
        
        if (totalPatients == 0) {
            return BigDecimal.ZERO;
        }
        
        return totalRevenus.divide(BigDecimal.valueOf(totalPatients), 2, RoundingMode.HALF_UP);
    }
    
    @Override
    public List<Statistique> generateStatistiquesForPeriod(Long idCabinet, LocalDate debut, LocalDate fin, String typePeriode) {
        // Implémenter la logique de génération de statistiques pour une période donnée
        // Cette méthode pourrait appeler les autres méthodes de calcul
        
        return statistiqueRepository.findByDateRange(debut, fin);
    }
    
    @Override
    public Statistique calculateCurrentMonthStatistiques(Long idCabinet) {
        YearMonth currentMonth = YearMonth.now();
        LocalDate debut = currentMonth.atDay(1);
        LocalDate fin = currentMonth.atEndOfMonth();
        
        return generateMonthlyStatistiques(idCabinet, currentMonth.getYear(), currentMonth.getMonthValue());
    }
    
    @Override
    public Statistique calculateCurrentYearStatistiques(Long idCabinet) {
        int currentYear = LocalDate.now().getYear();
        return generateYearlyStatistiques(idCabinet, currentYear);
    }
    
    @Override
    public boolean hasStatistiquesForPeriod(Long idCabinet, LocalDate debut, LocalDate fin) {
        return !statistiqueRepository.findByDateRange(debut, fin).isEmpty();
    }
}

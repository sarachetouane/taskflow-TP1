package cabinetMedical.service.impl;

import cabinetMedical.entities.Revenue;
import cabinetMedical.repository.api.RevenueRepository;
import cabinetMedical.service.api.RevenueService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class RevenueServiceImpl implements RevenueService {
    
    private final RevenueRepository revenueRepository;
    
    public RevenueServiceImpl() {
        this.revenueRepository = new cabinetMedical.repository.impl.RevenueRepositoryImpl();
    }
    
    @Override
    public Revenue save(Revenue revenue) {
        return revenueRepository.save(revenue);
    }
    
    @Override
    public Optional<Revenue> findById(Long id) {
        return revenueRepository.findById(id);
    }
    
    @Override
    public List<Revenue> findAll() {
        return revenueRepository.findAll();
    }
    
    @Override
    public Revenue update(Revenue revenue) {
        return revenueRepository.update(revenue);
    }
    
    @Override
    public boolean deleteById(Long id) {
        return revenueRepository.deleteById(id);
    }
    
    @Override
    public List<Revenue> findByIdCabinet(Long idCabinet) {
        return revenueRepository.findByIdCabinet(idCabinet);
    }
    
    @Override
    public List<Revenue> findByDateRange(LocalDate debut, LocalDate fin) {
        return revenueRepository.findByDateRange(debut, fin);
    }
    
    @Override
    public List<Revenue> findByTypeRevenue(String typeRevenue) {
        return revenueRepository.findByTypeRevenue(typeRevenue);
    }
    
    @Override
    public List<Revenue> findBySource(String source) {
        return revenueRepository.findBySource(source);
    }
    
    @Override
    public List<Revenue> findByIdPatient(Integer idPatient) {
        return revenueRepository.findByIdPatient(idPatient);
    }
    
    @Override
    public List<Revenue> findByPaye(Boolean paye) {
        return revenueRepository.findByPaye(paye);
    }
    
    @Override
    public List<Revenue> findByDateRevenue(LocalDate date) {
        return revenueRepository.findByDateRevenue(date);
    }
    
    @Override
    public BigDecimal calculateTotalRevenues(Long idCabinet, LocalDate debut, LocalDate fin) {
        return revenueRepository.sumByDateRange(debut, fin);
    }
    
    @Override
    public BigDecimal calculateTotalRevenuesByType(String typeRevenue, Long idCabinet, LocalDate debut, LocalDate fin) {
        return revenueRepository.sumByTypeRevenue(typeRevenue, debut, fin);
    }
    
    @Override
    public BigDecimal calculateTotalRevenuesBySource(String source, Long idCabinet, LocalDate debut, LocalDate fin) {
        return revenueRepository.sumBySource(source, debut, fin);
    }
    
    @Override
    public List<Revenue> findUnpaidRevenues(Long idCabinet) {
        return revenueRepository.findByPaye(false).stream()
                .filter(r -> r.getIdCabinet().equals(idCabinet))
                .toList();
    }
    
    @Override
    public Revenue markAsPaid(Long idRevenue, LocalDate datePaiement) {
        Optional<Revenue> revenue = revenueRepository.findById(idRevenue);
        if (revenue.isPresent()) {
            Revenue r = revenue.get();
            r.setPaye(true);
            r.setDatePaiement(datePaiement);
            return revenueRepository.update(r);
        }
        return null;
    }
    
    @Override
    public BigDecimal calculateOutstandingAmount(Long idCabinet) {
        List<Revenue> unpaidRevenues = findUnpaidRevenues(idCabinet);
        return unpaidRevenues.stream()
                .map(Revenue::getMontant)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    @Override
    public List<Revenue> generateMonthlyRevenues(Long idCabinet, int year, int month) {
        LocalDate debut = LocalDate.of(year, month, 1);
        LocalDate fin = debut.withDayOfMonth(debut.lengthOfMonth());
        return revenueRepository.findByDateRange(debut, fin).stream()
                .filter(r -> r.getIdCabinet().equals(idCabinet))
                .toList();
    }
}

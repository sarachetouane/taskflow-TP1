package cabinetMedical.service.impl;

import cabinetMedical.entities.Charge;
import cabinetMedical.entities.CabinetMedicale;
import cabinetMedical.repository.api.ChargeRepository;
import cabinetMedical.repository.api.CabinetMedicaleRepository;
import cabinetMedical.service.api.ChargeService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class ChargeServiceImpl implements ChargeService {
    
    private final ChargeRepository chargeRepository;
    private final CabinetMedicaleRepository cabinetRepository;
    
    public ChargeServiceImpl() {
        this.chargeRepository = new cabinetMedical.repository.impl.ChargeRepositoryImpl();
        this.cabinetRepository = new cabinetMedical.repository.impl.CabinetMedicaleRepositoryImpl();
    }
    
    @Override
    public Charge save(Charge charge) {
        return chargeRepository.save(charge);
    }
    
    @Override
    public Optional<Charge> findById(Long id) {
        return chargeRepository.findById(id);
    }
    
    @Override
    public List<Charge> findAll() {
        return chargeRepository.findAll();
    }
    
    @Override
    public Charge update(Charge charge) {
        return chargeRepository.update(charge);
    }
    
    @Override
    public boolean deleteById(Long id) {
        return chargeRepository.deleteById(id);
    }
    
    @Override
    public List<CabinetMedicale> findAllCabinets() {
        return cabinetRepository.findAll();
    }
    
    @Override
    public List<Charge> findByIdCabinet(Long idCabinet) {
        return chargeRepository.findByIdCabinet(idCabinet);
    }
    
    @Override
    public List<Charge> findByDateRange(LocalDate debut, LocalDate fin) {
        return chargeRepository.findByDateRange(debut, fin);
    }
    
    @Override
    public List<Charge> findByTypeCharge(String typeCharge) {
        return chargeRepository.findByTypeCharge(typeCharge);
    }
    
    @Override
    public List<Charge> findByCategorie(String categorie) {
        return chargeRepository.findByCategorie(categorie);
    }
    
    @Override
    public List<Charge> findByRecurrent(Boolean recurrent) {
        return chargeRepository.findByRecurrent(recurrent);
    }
    
    @Override
    public List<Charge> findByDateCharge(LocalDate date) {
        return chargeRepository.findByDateCharge(date);
    }
    
    @Override
    public BigDecimal calculateTotalCharges(Long idCabinet, LocalDate debut, LocalDate fin) {
        return chargeRepository.sumByDateRange(debut, fin);
    }
    
    @Override
    public BigDecimal calculateTotalChargesByType(String typeCharge, Long idCabinet, LocalDate debut, LocalDate fin) {
        return chargeRepository.sumByTypeCharge(typeCharge, debut, fin);
    }
    
    @Override
    public List<Charge> findRecurringCharges(Long idCabinet) {
        return chargeRepository.findByRecurrent(true).stream()
                .filter(c -> c.getIdCabinet().equals(idCabinet))
                .toList();
    }
    
    @Override
    public Charge createRecurringCharge(Charge charge, int frequenceMois) {
        charge.setRecurrent(true);
        charge.setFrequenceMois(frequenceMois);
        return chargeRepository.save(charge);
    }
    
    @Override
    public boolean hasRecurringCharges(Long idCabinet) {
        return !findRecurringCharges(idCabinet).isEmpty();
    }
    
    @Override
    public BigDecimal calculateMonthlyAverage(Long idCabinet) {
        List<Charge> charges = findByIdCabinet(idCabinet);
        if (charges.isEmpty()) {
            return BigDecimal.ZERO;
        }
        
        BigDecimal total = charges.stream()
                .filter(Charge::getRecurrent)
                .map(Charge::getMontant)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        long count = charges.stream()
                .filter(Charge::getRecurrent)
                .count();
        
        if (count == 0) {
            return BigDecimal.ZERO;
        }
        
        return total.divide(BigDecimal.valueOf(count), 2, BigDecimal.ROUND_HALF_UP);
    }
}

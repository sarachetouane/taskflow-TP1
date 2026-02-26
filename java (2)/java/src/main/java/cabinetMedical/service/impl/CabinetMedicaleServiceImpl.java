package cabinetMedical.service.impl;

import cabinetMedical.entities.CabinetMedicale;
import cabinetMedical.repository.api.CabinetMedicaleRepository;
import cabinetMedical.service.api.CabinetMedicaleService;

import java.util.List;
import java.util.Optional;

public class CabinetMedicaleServiceImpl implements CabinetMedicaleService {
    
    private final CabinetMedicaleRepository cabinetRepository;
    
    public CabinetMedicaleServiceImpl() {
        this.cabinetRepository = new cabinetMedical.repository.impl.CabinetMedicaleRepositoryImpl();
    }
    
    @Override
    public CabinetMedicale save(CabinetMedicale cabinet) {
        return cabinetRepository.save(cabinet);
    }
    
    @Override
    public Optional<CabinetMedicale> findById(Long id) {
        return cabinetRepository.findById(id);
    }
    
    @Override
    public List<CabinetMedicale> findAll() {
        return cabinetRepository.findAll();
    }
    
    @Override
    public CabinetMedicale update(CabinetMedicale cabinet) {
        return cabinetRepository.update(cabinet);
    }
    
    @Override
    public boolean deleteById(Long id) {
        return cabinetRepository.deleteById(id);
    }
    
    @Override
    public List<CabinetMedicale> findByNom(String nom) {
        return cabinetRepository.findByNom(nom);
    }
    
    @Override
    public List<CabinetMedicale> findBySpecialite(String specialite) {
        return cabinetRepository.findBySpecialite(specialite);
    }
    
    @Override
    public List<CabinetMedicale> findByActif(Boolean actif) {
        return cabinetRepository.findByActif(actif);
    }
    
    @Override
    public List<CabinetMedicale> findByVille(String ville) {
        return cabinetRepository.findByVille(ville);
    }
    
    @Override
    public CabinetMedicale activateCabinet(Long id) {
        Optional<CabinetMedicale> cabinet = cabinetRepository.findById(id);
        if (cabinet.isPresent()) {
            CabinetMedicale c = cabinet.get();
            c.setActif(true);
            return cabinetRepository.update(c);
        }
        return null;
    }
    
    @Override
    public CabinetMedicale deactivateCabinet(Long id) {
        Optional<CabinetMedicale> cabinet = cabinetRepository.findById(id);
        if (cabinet.isPresent()) {
            CabinetMedicale c = cabinet.get();
            c.setActif(false);
            return cabinetRepository.update(c);
        }
        return null;
    }
    
    @Override
    public List<CabinetMedicale> findActiveCabinets() {
        return cabinetRepository.findByActif(true);
    }
    
    @Override
    public boolean existsByNom(String nom) {
        return !cabinetRepository.findByNom(nom).isEmpty();
    }
    
    @Override
    public boolean existsByTelephone(String telephone) {
        return cabinetRepository.findAll().stream()
                .anyMatch(c -> telephone.equals(c.getTelephone()));
    }
    
    @Override
    public boolean existsByEmail(String email) {
        return cabinetRepository.findAll().stream()
                .anyMatch(c -> email.equals(c.getEmail()));
    }
}

package cabinetMedical.mvc.controllers;

import cabinetMedical.entities.CabinetMedicale;
import cabinetMedical.service.api.CabinetMedicaleService;
import java.util.List;

public class CabinetMedicaleController {
    
    private final CabinetMedicaleService cabinetService;
    
    public CabinetMedicaleController(CabinetMedicaleService cabinetService) {
        this.cabinetService = cabinetService;
    }
    
    // CRUD operations
    public CabinetMedicale createCabinet(CabinetMedicale cabinet) {
        return cabinetService.save(cabinet);
    }
    
    public CabinetMedicale updateCabinet(CabinetMedicale cabinet) {
        return cabinetService.update(cabinet);
    }
    
    public boolean deleteCabinet(Long id) {
        return cabinetService.deleteById(id);
    }
    
    public CabinetMedicale findCabinetById(Long id) {
        return cabinetService.findById(id).orElse(null);
    }
    
    public List<CabinetMedicale> getAllCabinets() {
        return cabinetService.findAll();
    }
    
    // Custom operations
    public List<CabinetMedicale> findCabinetsByNom(String nom) {
        return cabinetService.findByNom(nom);
    }
    
    public List<CabinetMedicale> findCabinetsBySpecialite(String specialite) {
        return cabinetService.findBySpecialite(specialite);
    }
    
    public List<CabinetMedicale> findActiveCabinets() {
        return cabinetService.findActiveCabinets();
    }
    
    public CabinetMedicale activateCabinet(Long id) {
        return cabinetService.activateCabinet(id);
    }
    
    public CabinetMedicale deactivateCabinet(Long id) {
        return cabinetService.deactivateCabinet(id);
    }
    
    // Business operations
    public boolean cabinetExistsByNom(String nom) {
        return cabinetService.existsByNom(nom);
    }
    
    public boolean cabinetExistsByTelephone(String telephone) {
        return cabinetService.existsByTelephone(telephone);
    }
    
    public boolean cabinetExistsByEmail(String email) {
        return cabinetService.existsByEmail(email);
    }
}

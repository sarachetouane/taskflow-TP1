package cabinetMedical.service.api;

import cabinetMedical.entities.CabinetMedicale;
import java.util.List;
import java.util.Optional;

public interface CabinetMedicaleService {
    
    // CRUD operations
    CabinetMedicale save(CabinetMedicale cabinet);
    Optional<CabinetMedicale> findById(Long id);
    List<CabinetMedicale> findAll();
    CabinetMedicale update(CabinetMedicale cabinet);
    boolean deleteById(Long id);
    
    // Custom queries
    List<CabinetMedicale> findByNom(String nom);
    List<CabinetMedicale> findBySpecialite(String specialite);
    List<CabinetMedicale> findByActif(Boolean actif);
    List<CabinetMedicale> findByVille(String ville);
    
    // Business operations
    CabinetMedicale activateCabinet(Long id);
    CabinetMedicale deactivateCabinet(Long id);
    List<CabinetMedicale> findActiveCabinets();
    boolean existsByNom(String nom);
    boolean existsByTelephone(String telephone);
    boolean existsByEmail(String email);
}

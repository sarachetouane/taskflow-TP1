package cabinetMedical.repository.api;

import cabinetMedical.entities.CabinetMedicale;
import java.util.List;
import java.util.Optional;

public interface CabinetMedicaleRepository {
    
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
    
    // Statistics
    long count();
    long countByActif(Boolean actif);
    long countBySpecialite(String specialite);
}

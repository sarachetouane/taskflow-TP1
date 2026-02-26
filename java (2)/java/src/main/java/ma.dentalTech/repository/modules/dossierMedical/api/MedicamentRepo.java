package ma.dentalTech.repository.modules.dossierMedical.api;

import ma.dentalTech.entities.dossierMedical.Medicament;
import ma.dentalTech.repository.common.CrudRepository;
import java.util.List;

public interface MedicamentRepo extends CrudRepository<Medicament, Long> {
    List<Medicament> findByNomContaining(String nom);
    List<Medicament> findByType(String type);
    List<Medicament> findByForme(String forme);

    List<Medicament> findByTypeMed(String type);

    List<Medicament> findMedicamentsEnRupture();

    void updateStock(Long id, Integer quantite);
}
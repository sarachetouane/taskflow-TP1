package ma.dentalTech.repository.modules.dossierMedical.api;

import ma.dentalTech.entities.dossierMedical.Prescription;
import ma.dentalTech.repository.common.CrudRepository;
import java.util.List;

public interface PrescriptionRepo extends CrudRepository<Prescription, Long> {
    List<Prescription> findByOrdonnanceId(Long ordonnanceId);
    List<Prescription> findByMedicamentId(Long medicamentId);

    void deleteByOrdonnanceId(Long ordonnanceId);
}
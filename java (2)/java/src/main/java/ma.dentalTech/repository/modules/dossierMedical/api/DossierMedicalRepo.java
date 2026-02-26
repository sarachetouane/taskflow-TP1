package ma.dentalTech.repository.modules.dossierMedical.api;

import ma.dentalTech.entities.dossierMedical.DossierMedical;
import ma.dentalTech.repository.common.CrudRepository;

import java.time.LocalDate;
import java.util.List;

public interface DossierMedicalRepo extends CrudRepository<DossierMedical, Long> {
    DossierMedical findByPatientId(Long patientId);
    List<DossierMedical> findByDateCreation(LocalDate date);

    int countDossiers();
}
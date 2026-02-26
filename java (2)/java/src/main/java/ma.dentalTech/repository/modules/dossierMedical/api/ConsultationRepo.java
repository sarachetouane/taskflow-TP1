package ma.dentalTech.repository.modules.dossierMedical.api;



import ma.dentalTech.entities.dossierMedical.Consultation;
import ma.dentalTech.repository.common.CrudRepository;

import java.time.LocalDate;
import java.util.List;

public interface ConsultationRepo extends CrudRepository<Consultation, Long> {
    List<Consultation> findByDossierMedicalId(Long dossierMedicalId);
    List<Consultation> findByDate(LocalDate date);
    List<Consultation> findByStatut(String statut);
}


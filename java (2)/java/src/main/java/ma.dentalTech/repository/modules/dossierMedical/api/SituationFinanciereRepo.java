package ma.dentalTech.repository.modules.dossierMedical.api;

import ma.dentalTech.entities.dossierMedical.SituationFinanciere;
import ma.dentalTech.repository.common.CrudRepository;
import java.util.List;

public interface SituationFinanciereRepo extends CrudRepository<SituationFinanciere, Long> {
    SituationFinanciere findByDossierMedicalId(Long dossierMedicalId);
    List<SituationFinanciere> findByStatut(String statut);

    void updateMontants(Long id, Double totalActes, Double totalPaye, Double credit);
}
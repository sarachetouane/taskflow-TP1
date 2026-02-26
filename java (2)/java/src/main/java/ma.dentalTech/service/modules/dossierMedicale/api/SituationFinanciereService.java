package ma.dentalTech.service.modules.dossierMedicale.api;



import ma.dentalTech.entities.dossierMedical.SituationFinanciere;
import java.util.List;

public interface SituationFinanciereService {
    List<SituationFinanciere> getAllSituations();
    SituationFinanciere getSituationById(Long id);
    void createSituation(SituationFinanciere situation);
    void updateSituation(SituationFinanciere situation);
    void deleteSituation(Long id);
    SituationFinanciere getSituationByDossierMedical(Long dossierMedicalId);
    List<SituationFinanciere> getSituationsByStatut(String statut);
    void updateMontants(Long id, Double totalActes, Double totalPaye, Double credit);
}
package ma.dentalTech.mvc.controllers;

import ma.dentalTech.entities.dossierMedical.SituationFinanciere;
import ma.dentalTech.service.modules.dossierMedicale.api.SituationFinanciereService;
import ma.dentalTech.service.modules.dossierMedicale.impl.SituationFinanciereServiceImpl;

import java.util.List;

public class SituationFinanciereController {

    private final SituationFinanciereService service = new SituationFinanciereServiceImpl();

    public List<SituationFinanciere> getAll() {
        return service.getAllSituations();
    }

    public SituationFinanciere getById(Long id) {
        return service.getSituationById(id);
    }

    public SituationFinanciere getByDossierMedical(Long dossierMedicalId) {
        return service.getSituationByDossierMedical(dossierMedicalId);
    }

    public void ajouter(SituationFinanciere situation) {
        service.createSituation(situation);
    }

    public void modifier(SituationFinanciere situation) {
        service.updateSituation(situation);
    }

    public void supprimer(Long id) {
        service.deleteSituation(id);
    }

    public List<SituationFinanciere> getByStatut(String statut) {
        return service.getSituationsByStatut(statut);
    }

    public void updateMontants(Long id, Double totalActes, Double totalPaye, Double credit) {
        service.updateMontants(id, totalActes, totalPaye, credit);
    }
}

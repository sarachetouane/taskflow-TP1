package ma.dentalTech.mvc.controllers;

import ma.dentalTech.entities.dossierMedical.InterventionMedecin;
import ma.dentalTech.service.modules.dossierMedicale.api.InterventionMedecinService;
import ma.dentalTech.service.modules.dossierMedicale.impl.InterventionMedecinServiceImpl;

import java.util.List;

public class InterventionMedecinController {

    private final InterventionMedecinService service = new InterventionMedecinServiceImpl();

    public List<InterventionMedecin> getAll() {
        return service.getAllInterventions();
    }

    public List<InterventionMedecin> getByConsultation(Long consultationId) {
        return service.getInterventionsByConsultation(consultationId);
    }

    public void create(Double prix, Integer numDent, Long consultationId, Long acteId) {
        InterventionMedecin im = new InterventionMedecin();
        im.setprixDePatient(prix);
        im.setNumDent(numDent);
        im.setConsultationId(consultationId);
        im.setActeId(acteId);
        service.createIntervention(im);
    }

    public void update(Long id, Double prix, Integer numDent, Long consultationId, Long acteId) {
        InterventionMedecin im = service.getInterventionById(id);
        im.setprixDePatient(prix);
        im.setNumDent(numDent);
        im.setConsultationId(consultationId);
        im.setActeId(acteId);
        service.updateIntervention(im);
    }

    public void delete(Long id) {
        service.deleteIntervention(id);
    }

    public Double totalByConsultation(Long consultationId) {
        return service.calculateTotalByConsultation(consultationId);
    }
}

package ma.mvc.controllers;

import ma.entities.classes.Antecedent;
import ma.service.PatientAntecedentService;

import java.util.List;

public class PatientAntecedentController {

    private final PatientAntecedentService service =
            new PatientAntecedentService();

    public List<Antecedent> loadAntecedents(Long patientId) {
        return service.getAntecedentsByPatient(patientId);
    }

    public void addAntecedent(Long patientId, Long antecedentId) {
        service.linkAntecedent(patientId, antecedentId);
    }

    public void removeAntecedent(Long patientId, Long antecedentId) {
        service.unlinkAntecedent(patientId, antecedentId);
    }
}

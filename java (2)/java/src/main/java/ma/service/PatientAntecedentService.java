package ma.service;
import ma.entities.classes.Antecedent;
import ma.repository.PatientAntecedentRepository;

import java.util.List;

public class PatientAntecedentService {

    private final PatientAntecedentRepository repo =
            new PatientAntecedentRepository();

    public List<Antecedent> getAntecedentsByPatient(Long patientId) {
        return repo.findByPatientId(patientId);
    }

    public void linkAntecedent(Long patientId, Long antecedentId) {
        repo.add(patientId, antecedentId);
    }

    public void unlinkAntecedent(Long patientId, Long antecedentId) {
        repo.delete(patientId, antecedentId);
    }
}

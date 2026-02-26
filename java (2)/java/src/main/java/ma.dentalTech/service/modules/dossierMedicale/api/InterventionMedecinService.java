package ma.dentalTech.service.modules.dossierMedicale.api;

import ma.dentalTech.entities.dossierMedical.InterventionMedecin;
import java.util.List;

public interface InterventionMedecinService {
    List<InterventionMedecin> getAllInterventions();
    InterventionMedecin getInterventionById(Long id);
    void createIntervention(InterventionMedecin intervention);
    void updateIntervention(InterventionMedecin intervention);
    void deleteIntervention(Long id);
    List<InterventionMedecin> getInterventionsByConsultation(Long consultationId);
    List<InterventionMedecin> getInterventionsByActe(Long acteId);
    Double calculateTotalByConsultation(Long consultationId);
}
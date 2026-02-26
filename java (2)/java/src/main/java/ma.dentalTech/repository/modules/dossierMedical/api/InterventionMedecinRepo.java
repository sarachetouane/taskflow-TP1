package ma.dentalTech.repository.modules.dossierMedical.api;

import ma.dentalTech.entities.dossierMedical.InterventionMedecin;
import ma.dentalTech.repository.common.CrudRepository;
import java.util.List;

public interface InterventionMedecinRepo extends CrudRepository<InterventionMedecin, Long> {
        List<InterventionMedecin> findByConsultationId(Long consultationId);
        List<InterventionMedecin> findByActeId(Long acteId);
        Double calculateTotalByConsultation(Long consultationId);
    }

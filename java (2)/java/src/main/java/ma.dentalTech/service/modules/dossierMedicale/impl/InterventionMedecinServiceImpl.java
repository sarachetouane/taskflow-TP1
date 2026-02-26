package ma.dentalTech.service.modules.dossierMedicale.impl;
import ma.dentalTech.entities.dossierMedical.InterventionMedecin;
import ma.dentalTech.repository.modules.dossierMedical.api.InterventionMedecinRepo;
import ma.dentalTech.repository.modules.dossierMedical.impl.InterventionMedecinRepoImpl;
import ma.dentalTech.service.modules.dossierMedicale.api.InterventionMedecinService;
import java.util.List;

public class InterventionMedecinServiceImpl implements InterventionMedecinService {
    private final InterventionMedecinRepo interventionRepository = new InterventionMedecinRepoImpl();

    @Override
    public List<InterventionMedecin> getAllInterventions() {
        return interventionRepository.findAll();
    }

    @Override
    public InterventionMedecin getInterventionById(Long id) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        InterventionMedecin intervention = interventionRepository.findById(id);
        if (intervention == null) throw new RuntimeException("Intervention non trouvée avec l'ID: " + id);
        return intervention;
    }

    @Override
    public void createIntervention(InterventionMedecin intervention) {
        if (intervention == null) throw new IllegalArgumentException("L'intervention ne peut pas être null");
        validateIntervention(intervention);
        interventionRepository.create(intervention);
    }

    @Override
    public void updateIntervention(InterventionMedecin intervention) {
        if (intervention == null || intervention.getId() == null)
            throw new IllegalArgumentException("L'intervention et son ID ne peuvent pas être null");
        validateIntervention(intervention);
        interventionRepository.update(intervention);
    }

    @Override
    public void deleteIntervention(Long id) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        interventionRepository.deleteById(id);
    }

    @Override
    public List<InterventionMedecin> getInterventionsByConsultation(Long consultationId) {
        if (consultationId == null) throw new IllegalArgumentException("L'ID de la consultation ne peut pas être null");
        return interventionRepository.findByConsultationId(consultationId);
    }

    @Override
    public List<InterventionMedecin> getInterventionsByActe(Long acteId) {
        if (acteId == null) throw new IllegalArgumentException("L'ID de l'acte ne peut pas être null");
        return interventionRepository.findByActeId(acteId);
    }

    @Override
    public Double calculateTotalByConsultation(Long consultationId) {
        if (consultationId == null) throw new IllegalArgumentException("L'ID de la consultation ne peut pas être null");
        Double total = interventionRepository.calculateTotalByConsultation(consultationId);
        return total != null ? total : 0.0;
    }

    private void validateIntervention(InterventionMedecin intervention) {
        if (intervention.getprixDePatient() == null || intervention.getprixDePatient() <= 0)
            throw new IllegalArgumentException("Le prix patient doit être positif");
        if (intervention.getConsultationId() == null)
            throw new IllegalArgumentException("L'ID de la consultation est requis");
        if (intervention.getActeId() == null)
            throw new IllegalArgumentException("L'ID de l'acte est requis");

        // Validation du numéro de dent (optionnel, entre 1 et 32)
        if (intervention.getNumDent() != null && (intervention.getNumDent() < 1 || intervention.getNumDent() > 32))
            throw new IllegalArgumentException("Le numéro de dent doit être entre 1 et 32");
    }
}
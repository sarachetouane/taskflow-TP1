package ma.dentalTech.service.modules.dossierMedicale.impl;


import ma.dentalTech.entities.dossierMedical.Ordonnance;
import ma.dentalTech.repository.modules.dossierMedical.api.OrdonnanceRepo;
import ma.dentalTech.repository.modules.dossierMedical.impl.OrdonnanceRepoImpl;
import ma.dentalTech.service.modules.dossierMedicale.api.OrdonnanceService;
import java.time.LocalDate;
import java.util.List;

public class OrdonnanceServiceImpl implements OrdonnanceService {
    private final OrdonnanceRepo ordonnanceRepository = new OrdonnanceRepoImpl();

    @Override
    public List<Ordonnance> getAllOrdonnances() {
        return ordonnanceRepository.findAll();
    }

    @Override
    public Ordonnance getOrdonnanceById(Long id) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        Ordonnance ordonnance = ordonnanceRepository.findById(id);
        if (ordonnance == null) throw new RuntimeException("Ordonnance non trouvée avec l'ID: " + id);
        return ordonnance;
    }

    @Override
    public void createOrdonnance(Ordonnance ordonnance) {
        if (ordonnance == null) throw new IllegalArgumentException("L'ordonnance ne peut pas être null");
        validateOrdonnance(ordonnance);
        ordonnanceRepository.create(ordonnance);
    }

    @Override
    public void updateOrdonnance(Ordonnance ordonnance) {
        if (ordonnance == null || ordonnance.getId() == null)
            throw new IllegalArgumentException("L'ordonnance et son ID ne peuvent pas être null");
        validateOrdonnance(ordonnance);
        ordonnanceRepository.update(ordonnance);
    }

    @Override
    public void deleteOrdonnance(Long id) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        ordonnanceRepository.deleteById(id);
    }

    @Override
    public List<Ordonnance> getOrdonnancesByDossierMedical(Long dossierMedicalId) {
        if (dossierMedicalId == null) throw new IllegalArgumentException("L'ID du dossier médical ne peut pas être null");
        return ordonnanceRepository.findByDossierMedicalId(dossierMedicalId);
    }

    @Override
    public List<Ordonnance> getOrdonnancesByConsultation(Long consultationId) {
        if (consultationId == null) throw new IllegalArgumentException("L'ID de la consultation ne peut pas être null");
        return ordonnanceRepository.findByConsultationId(consultationId);
    }

    @Override
    public List<Ordonnance> getOrdonnancesByDate(LocalDate date) {
        if (date == null) throw new IllegalArgumentException("La date ne peut pas être null");
        return ordonnanceRepository.findByDate(date);
    }

    private void validateOrdonnance(Ordonnance ordonnance) {
        if (ordonnance.getDate() == null)
            throw new IllegalArgumentException("La date de l'ordonnance est requise");
        if (ordonnance.getDossierMedical() == null || ordonnance.getDossierMedical().getId() == null)
            throw new IllegalArgumentException("Le dossier médical est requis");
        if (ordonnance.getConsultation() == null || ordonnance.getConsultation().getId() == null)
            throw new IllegalArgumentException("La consultation est requise");
    }
}
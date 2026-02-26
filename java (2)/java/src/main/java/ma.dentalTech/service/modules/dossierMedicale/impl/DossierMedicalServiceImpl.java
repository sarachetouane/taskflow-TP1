package ma.dentalTech.service.modules.dossierMedicale.impl;


import ma.dentalTech.entities.dossierMedical.DossierMedical;
import ma.dentalTech.repository.modules.dossierMedical.api.DossierMedicalRepo;
import ma.dentalTech.repository.modules.dossierMedical.impl.DossierMedicalRepoImpl;
import ma.dentalTech.service.modules.dossierMedicale.api.DossierMedicalService;
import java.time.LocalDate;
import java.util.List;

public class DossierMedicalServiceImpl implements DossierMedicalService {
    private final DossierMedicalRepo dossierMedicalRepository = new DossierMedicalRepoImpl();

    @Override
    public List<DossierMedical> getAllDossiers() {
        return dossierMedicalRepository.findAll();
    }

    @Override
    public DossierMedical getDossierById(Long id) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        DossierMedical dossier = dossierMedicalRepository.findById(id);
        if (dossier == null) throw new RuntimeException("Dossier médical non trouvé avec l'ID: " + id);
        return dossier;
    }

    @Override
    public void createDossier(DossierMedical dossierMedical) {
        if (dossierMedical == null) throw new IllegalArgumentException("Le dossier médical ne peut pas être null");
        validateDossierMedical(dossierMedical);
        dossierMedicalRepository.create(dossierMedical);
    }

    @Override
    public void updateDossier(DossierMedical dossierMedical) {
        if (dossierMedical == null || dossierMedical.getId() == null)
            throw new IllegalArgumentException("Le dossier médical et son ID ne peuvent pas être null");
        validateDossierMedical(dossierMedical);
        dossierMedicalRepository.update(dossierMedical);
    }

    @Override
    public void deleteDossier(Long id) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        dossierMedicalRepository.deleteById(id);
    }

    @Override
    public DossierMedical getDossierByPatient(Long patientId) {
        if (patientId == null) throw new IllegalArgumentException("L'ID du patient ne peut pas être null");
        return dossierMedicalRepository.findByPatientId(patientId);
    }

    @Override
    public List<DossierMedical> getDossiersByDate(LocalDate date) {
        if (date == null) throw new IllegalArgumentException("La date ne peut pas être null");
        return dossierMedicalRepository.findByDateCreation(date);
    }

    @Override
    public int countDossiers() {
        return dossierMedicalRepository.countDossiers();
    }

    private void validateDossierMedical(DossierMedical dossierMedical) {
        if (dossierMedical.getDateCreation() == null)
            throw new IllegalArgumentException("La date de création est requise");
        if (dossierMedical.getPatientId() == null)
            throw new IllegalArgumentException("L'ID du patient est requis");
    }
}
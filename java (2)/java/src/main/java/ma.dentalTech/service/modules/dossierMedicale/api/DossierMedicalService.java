package ma.dentalTech.service.modules.dossierMedicale.api;


import ma.dentalTech.entities.dossierMedical.DossierMedical;
import java.time.LocalDate;
import java.util.List;

public interface DossierMedicalService {
    List<DossierMedical> getAllDossiers();
    DossierMedical getDossierById(Long id);
    void createDossier(DossierMedical dossierMedical);
    void updateDossier(DossierMedical dossierMedical);
    void deleteDossier(Long id);
    DossierMedical getDossierByPatient(Long patientId);
    List<DossierMedical> getDossiersByDate(LocalDate date);
    int countDossiers();
}
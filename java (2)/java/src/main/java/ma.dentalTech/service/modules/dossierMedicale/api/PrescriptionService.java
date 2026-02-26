package ma.dentalTech.service.modules.dossierMedicale.api;


import ma.dentalTech.entities.dossierMedical.Prescription;
import java.util.List;

public interface PrescriptionService {
    List<Prescription> getAllPrescriptions();
    Prescription getPrescriptionById(Long id);
    void createPrescription(Prescription prescription);
    void updatePrescription(Prescription prescription);
    void deletePrescription(Long id);
    List<Prescription> getPrescriptionsByOrdonnance(Long ordonnanceId);
    List<Prescription> getPrescriptionsByMedicament(Long medicamentId);
    void deletePrescriptionsByOrdonnance(Long ordonnanceId);
}
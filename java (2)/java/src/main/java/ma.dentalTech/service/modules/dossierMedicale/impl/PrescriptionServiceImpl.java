package ma.dentalTech.service.modules.dossierMedicale.impl;



import ma.dentalTech.entities.dossierMedical.Prescription;
import ma.dentalTech.repository.modules.dossierMedical.api.PrescriptionRepo;
import ma.dentalTech.repository.modules.dossierMedical.impl.PrescriptionRepoImpl;
import ma.dentalTech.service.modules.dossierMedicale.api.PrescriptionService;
import java.util.List;

public class PrescriptionServiceImpl implements PrescriptionService {
    private final PrescriptionRepo prescriptionRepository = new PrescriptionRepoImpl();

    @Override
    public List<Prescription> getAllPrescriptions() {
        return prescriptionRepository.findAll();
    }

    @Override
    public Prescription getPrescriptionById(Long id) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        Prescription prescription = prescriptionRepository.findById(id);
        if (prescription == null) throw new RuntimeException("Prescription non trouvée avec l'ID: " + id);
        return prescription;
    }

    @Override
    public void createPrescription(Prescription prescription) {
        if (prescription == null) throw new IllegalArgumentException("La prescription ne peut pas être null");
        validatePrescription(prescription);
        prescriptionRepository.create(prescription);
    }

    @Override
    public void updatePrescription(Prescription prescription) {
        if (prescription == null || prescription.getId() == null)
            throw new IllegalArgumentException("La prescription et son ID ne peuvent pas être null");
        validatePrescription(prescription);
        prescriptionRepository.update(prescription);
    }

    @Override
    public void deletePrescription(Long id) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        prescriptionRepository.deleteById(id);
    }

    @Override
    public List<Prescription> getPrescriptionsByOrdonnance(Long ordonnanceId) {
        if (ordonnanceId == null) throw new IllegalArgumentException("L'ID de l'ordonnance ne peut pas être null");
        return prescriptionRepository.findByOrdonnanceId(ordonnanceId);
    }

    @Override
    public List<Prescription> getPrescriptionsByMedicament(Long medicamentId) {
        if (medicamentId == null) throw new IllegalArgumentException("L'ID du médicament ne peut pas être null");
        return prescriptionRepository.findByMedicamentId(medicamentId);
    }

    @Override
    public void deletePrescriptionsByOrdonnance(Long ordonnanceId) {
        if (ordonnanceId == null) throw new IllegalArgumentException("L'ID de l'ordonnance ne peut pas être null");
        prescriptionRepository.deleteByOrdonnanceId(ordonnanceId);
    }

    private void validatePrescription(Prescription prescription) {
        if (prescription.getQuantite() == null || prescription.getQuantite() <= 0)
            throw new IllegalArgumentException("La quantité doit être positive");
        if (prescription.getFrequence() == null || prescription.getFrequence().trim().isEmpty())
            throw new IllegalArgumentException("La fréquence est requise");
        if (prescription.getDureeEnJours() == null || prescription.getDureeEnJours() <= 0)
            throw new IllegalArgumentException("La durée en jours doit être positive");
        if (prescription.getOrdonnance() == null || prescription.getOrdonnance().getId() == null)
            throw new IllegalArgumentException("L'ordonnance est requise");
        if (prescription.getMedicament() == null || prescription.getMedicament().getId() == null)
            throw new IllegalArgumentException("Le médicament est requis");
    }
}
package ma.dentalTech.mvc.controllers;

import ma.dentalTech.entities.dossierMedical.Prescription;
import ma.dentalTech.service.modules.dossierMedicale.api.PrescriptionService;
import ma.dentalTech.service.modules.dossierMedicale.impl.PrescriptionServiceImpl;

import java.util.List;

public class PrescriptionController {

    private final PrescriptionService service = new PrescriptionServiceImpl();

    public List<Prescription> getAll() {
        return service.getAllPrescriptions();
    }

    public void ajouter(Prescription prescription) {
        service.createPrescription(prescription);
    }

    public void modifier(Prescription prescription) {
        service.updatePrescription(prescription);
    }

    public void supprimer(Long id) {
        service.deletePrescription(id);
    }

    public List<Prescription> getByOrdonnance(Long ordonnanceId) {
        return service.getPrescriptionsByOrdonnance(ordonnanceId);
    }
}

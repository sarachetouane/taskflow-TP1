package ma.dentalTech.mvc.controllers;

import ma.dentalTech.entities.dossierMedical.DossierMedical;
import ma.dentalTech.service.modules.dossierMedicale.api.DossierMedicalService;
import ma.dentalTech.service.modules.dossierMedicale.impl.DossierMedicalServiceImpl;

import java.time.LocalDate;
import java.util.List;

public class DossierMedicalController {

    private final DossierMedicalService dossierService = new DossierMedicalServiceImpl();

    public List<DossierMedical> getAllDossiers() {
        return dossierService.getAllDossiers();
    }

    public DossierMedical getDossierById(Long id) {
        return dossierService.getDossierById(id);
    }

    public void ajouterDossier(DossierMedical dossierMedical) {
        dossierService.createDossier(dossierMedical);
    }

    public void modifierDossier(DossierMedical dossierMedical) {
        dossierService.updateDossier(dossierMedical);
    }

    public void supprimerDossier(Long id) {
        dossierService.deleteDossier(id);
    }

    public DossierMedical getDossierByPatient(Long patientId) {
        return dossierService.getDossierByPatient(patientId);
    }

    public List<DossierMedical> getDossiersByDate(LocalDate date) {
        return dossierService.getDossiersByDate(date);
    }

    public int countDossiers() {
        return dossierService.countDossiers();
    }
}

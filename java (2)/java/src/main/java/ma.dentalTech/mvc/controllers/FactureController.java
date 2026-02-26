package ma.dentalTech.mvc.controllers;



import ma.dentalTech.entities.dossierMedical.Facture;
import ma.dentalTech.service.modules.dossierMedicale.api.FactureService;
import ma.dentalTech.service.modules.dossierMedicale.impl.FactureServiceImpl;

import java.time.LocalDate;
import java.util.List;

public class FactureController {
    private final FactureService factureService = new FactureServiceImpl();

    public List<Facture> getAllFactures() {
        return factureService.getAllFactures();
    }

    public Facture getFactureById(Long id) {
        return factureService.getFactureById(id);
    }

    public void createFacture(Facture facture) {
        factureService.createFacture(facture);
    }

    public void updateFacture(Facture facture) {
        factureService.updateFacture(facture);
    }

    public void deleteFacture(Long id) {
        factureService.deleteFacture(id);
    }

    public List<Facture> getFacturesByDossierMedical(Long dossierMedicalId) {
        return factureService.getFacturesByDossierMedical(dossierMedicalId);
    }
}
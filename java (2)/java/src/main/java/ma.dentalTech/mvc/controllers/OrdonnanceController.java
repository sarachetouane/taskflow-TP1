package ma.dentalTech.mvc.controllers;

import ma.dentalTech.entities.dossierMedical.Ordonnance;
import ma.dentalTech.service.modules.dossierMedicale.api.OrdonnanceService;
import ma.dentalTech.service.modules.dossierMedicale.impl.OrdonnanceServiceImpl;

import java.time.LocalDate;
import java.util.List;

public class OrdonnanceController {

    private final OrdonnanceService service = new OrdonnanceServiceImpl();

    public List<Ordonnance> getAllOrdonnances() {
        return service.getAllOrdonnances();
    }

    public Ordonnance getOrdonnanceById(Long id) {
        return service.getOrdonnanceById(id);
    }

    public void ajouterOrdonnance(Ordonnance ordonnance) {
        service.createOrdonnance(ordonnance);
    }

    public void modifierOrdonnance(Ordonnance ordonnance) {
        service.updateOrdonnance(ordonnance);
    }

    public void supprimerOrdonnance(Long id) {
        service.deleteOrdonnance(id);
    }

    public List<Ordonnance> getByDossierMedical(Long dossierId) {
        return service.getOrdonnancesByDossierMedical(dossierId);
    }

    public List<Ordonnance> getByConsultation(Long consultationId) {
        return service.getOrdonnancesByConsultation(consultationId);
    }

    public List<Ordonnance> getByDate(LocalDate date) {
        return service.getOrdonnancesByDate(date);
    }
}

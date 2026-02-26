package ma.dentalTech.mvc.controllers;

import ma.dentalTech.entities.dossierMedical.Medicament;
import ma.dentalTech.service.modules.dossierMedicale.api.MedicamentService;
import ma.dentalTech.service.modules.dossierMedicale.impl.MedicamentServiceImpl;

import java.util.List;

public class MedicamentController {

    private final MedicamentService service = new MedicamentServiceImpl();

    public List<Medicament> getAllMedicaments() {
        return service.getAllMedicaments();
    }

    public void ajouterMedicament(Medicament medicament) {
        service.createMedicament(medicament);
    }

    public void modifierMedicament(Medicament medicament) {
        service.updateMedicament(medicament);
    }

    public void supprimerMedicament(Long id) {
        service.deleteMedicament(id);
    }

    public List<Medicament> rechercherParNom(String nom) {
        return service.searchMedicamentsByNom(nom);
    }

    public List<Medicament> getMedicamentsEnRupture() {
        return service.getMedicamentsEnRupture();
    }
}

package ma.dentalTech.mvc.controllers;

import ma.dentalTech.entities.patient.Antecedent;
import ma.dentalTech.entities.patient.Patient;
import ma.dentalTech.entities.enums.*;
import ma.dentalTech.service.modules.patient.api.AntecedentService;

import java.util.List;
import java.util.Optional;

public class AntecedentController {

    private final AntecedentService service;

    public AntecedentController(AntecedentService service) {
        this.service = service;
    }

    public List<Antecedent> listAntecedents() {
        return service.getAll();
    }

    public Antecedent getAntecedent(Long id) {
        return service.getById(id);
    }

    public void addAntecedent(String nom, CategorieAntecedent categorie, NiveauRisque niveau) {
        Antecedent a = new Antecedent();
        a.setNom(nom);
        a.setCategorie(categorie);
        a.setNiveauRisque(niveau);

        service.create(a);
    }

    public void updateAntecedent(Long id, String nom, CategorieAntecedent categorie, NiveauRisque niveau) {
        Antecedent a = service.getById(id);
        if (a == null) throw new RuntimeException("Antecedent introuvable");

        // Mettre à jour les champs directement
        a.setNom(nom);
        a.setCategorie(categorie);
        a.setNiveauRisque(niveau);

        service.update(a);
    }

    public void deleteAntecedent(Long id) {
        service.deleteById(id);
    }

    public List<Patient> getPatients(Long antecedentId) {
        return service.getPatientsHavingAntecedent(antecedentId);
    }
}

package ma.dentalTech.mvc.controllers;

import ma.dentalTech.entities.dossierMedical.Acte;
import ma.dentalTech.repository.modules.dossierMedical.api.ActeRepository;
import ma.dentalTech.repository.modules.dossierMedical.impl.ActeRepositoryImpl;

import java.util.List;

public class ActeController {

    private final ActeRepository acteRepository;

    public ActeController() {
        this.acteRepository = new ActeRepositoryImpl();
    }

    public List<Acte> getAllActes() {
        return acteRepository.findAll();
    }

    public void ajouterActe(String libelle, String categorie, Double prix) {
        Acte acte = new Acte();
        acte.setLibelle(libelle);
        acte.setCategorie(categorie);
        acte.setPrixDeBase(prix);
        acteRepository.create(acte);
    }

    public void modifierActe(Long id, String libelle, String categorie, Double prix) {
        Acte acte = acteRepository.findById(id);
        if (acte != null) {
            acte.setLibelle(libelle);
            acte.setCategorie(categorie);
            acte.setPrixDeBase(prix);
            acteRepository.update(acte);
        }
    }

    public void supprimerActe(Long id) {
        acteRepository.deleteById(id);
    }

    public List<Acte> rechercherParCategorie(String categorie) {
        return acteRepository.findByCategorie(categorie);
    }

    public List<Acte> rechercherParLibelle(String libelle) {
        return acteRepository.findByLibelleContaining(libelle);
    }
}

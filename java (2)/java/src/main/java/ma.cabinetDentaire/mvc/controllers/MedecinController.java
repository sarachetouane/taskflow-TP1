package ma.cabinetDentaire.mvc.controllers;

import ma.cabinetDentaire.entities.Medecin;
import ma.cabinetDentaire.service.modules.MedecinService;

import java.util.List;
import java.util.Optional;

public class MedecinController {

    private final MedecinService service;

    public MedecinController(MedecinService service) {
        this.service = service;
        this.initController();
    }
    private void initController() {
        lister();
    }



    public void creer(Medecin medecin) {
        service.creerMedecin(medecin);
    }

    public void modifier(Medecin medecin) {
        service.modifierMedecin(medecin);
    }

    public void supprimer(Long id) {
        service.supprimerMedecinParId(id);
    }

    public Optional<Medecin> trouverParId(Long id) {
        return service.trouverParId(id);
    }

    public List<Medecin> lister() {
        return service.listerMedecins();
    }



    public List<Medecin> rechercherParNom(String nom) {
        return service.rechercherParNom(nom);
    }

    public List<Medecin> rechercherParSpecialite(String specialite) {
        return service.rechercherParSpecialite(specialite);
    }
}

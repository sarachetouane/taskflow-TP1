package ma.cabinetDentaire.service.modules;


import ma.cabinetDentaire.entities.Medecin;
import ma.cabinetDentaire.repository.modules.Medecin.MedecinRepository;

import java.util.List;
import java.util.Optional;

public class MedecinService {

    private final MedecinRepository medecinRepository;


    public MedecinService(MedecinRepository medecinRepository) {
        this.medecinRepository = medecinRepository;
    }


    public void creerMedecin(Medecin medecin) {
        verifierMedecin(medecin);
        medecinRepository.create(medecin);
    }


    public void modifierMedecin(Medecin medecin) {
        if (medecin.getIdUser() == null) {
            throw new IllegalArgumentException("ID médecin requis pour la modification");
        }
        verifierMedecin(medecin);
        medecinRepository.update(medecin);
    }


    public void supprimerMedecin(Medecin medecin) {
        if (medecin != null) {
            medecinRepository.delete(medecin);
        }
    }

    public void supprimerMedecinParId(Long id) {
        medecinRepository.deleteById(id);
    }


    public Optional<Medecin> trouverParId(Long id) {
        return medecinRepository.findById(id);
    }

    public Optional<Medecin> trouverParLogin(String login) {
        return medecinRepository.findByLogin(login);
    }

    public Optional<Medecin> trouverParCin(String cin) {
        return medecinRepository.findByCin(cin);
    }

    public List<Medecin> listerMedecins() {
        return medecinRepository.findAll();
    }

    public List<Medecin> rechercherParSpecialite(String specialite) {
        return medecinRepository.findAllBySpecialite(specialite);
    }

    public List<Medecin> rechercherParNom(String nom) {
        return medecinRepository.findAllByNomContaining(nom);
    }


    private void verifierMedecin(Medecin m) {

        if (m == null) {
            throw new IllegalArgumentException("Médecin ne peut pas être null");
        }
        if (m.getNom() == null || m.getNom().isBlank()) {
            throw new IllegalArgumentException("Nom obligatoire");
        }
        if (m.getLogin() == null || m.getLogin().isBlank()) {
            throw new IllegalArgumentException("Login obligatoire");
        }
        if (m.getMotDePass() == null || m.getMotDePass().isBlank()) {
            throw new IllegalArgumentException("Mot de passe obligatoire");
        }
        if (m.getSpecialite() == null || m.getSpecialite().isBlank()) {
            throw new IllegalArgumentException("Spécialité obligatoire");
        }
        if (m.getSexe() == null) {
            throw new IllegalArgumentException("Sexe obligatoire");
        }
        if (m.getDateNaissance() == null) {
            throw new IllegalArgumentException("Date de naissance obligatoire");
        }
        if (m.getDateRecrutement() == null) {
            throw new IllegalArgumentException("Date de recrutement obligatoire");
        }
    }
}


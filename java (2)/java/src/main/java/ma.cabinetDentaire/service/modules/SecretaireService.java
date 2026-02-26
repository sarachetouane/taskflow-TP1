package ma.cabinetDentaire.service.modules;


import ma.cabinetDentaire.entities.Secretaire;
import ma.cabinetDentaire.repository.modules.Secretaire.SecretaireRepository;

import java.util.List;
import java.util.Optional;

public class SecretaireService {

    private final SecretaireRepository secretaireRepository;


    public SecretaireService(SecretaireRepository secretaireRepository) {
        this.secretaireRepository = secretaireRepository;
    }


    public void creerSecretaire(Secretaire secretaire) {
        verifierSecretaire(secretaire);
        secretaireRepository.create(secretaire);
    }


    public void modifierSecretaire(Secretaire secretaire) {
        if (secretaire.getIdUser() == null) {
            throw new IllegalArgumentException("ID secrétaire requis pour la modification");
        }
        verifierSecretaire(secretaire);
        secretaireRepository.update(secretaire);
    }


    public void supprimerSecretaire(Secretaire secretaire) {
        if (secretaire != null) {
            secretaireRepository.delete(secretaire);
        }
    }

    public void supprimerSecretaireParId(Long id) {
        secretaireRepository.deleteById(id);
    }


    public Optional<Secretaire> trouverParId(Long id) {
        return secretaireRepository.findById(id);
    }

    public Optional<Secretaire> trouverParLogin(String login) {
        return secretaireRepository.findByLogin(login);
    }

    public Optional<Secretaire> trouverParCin(String cin) {
        return secretaireRepository.findByCin(cin);
    }

    public List<Secretaire> listerSecretaires() {
        return secretaireRepository.findAll();
    }

    public List<Secretaire> rechercherParNom(String nom) {
        return secretaireRepository.findAllByNomContaining(nom);
    }


    private void verifierSecretaire(Secretaire s) {

        if (s == null) {
            throw new IllegalArgumentException("Secrétaire ne peut pas être null");
        }
        if (s.getNom() == null || s.getNom().isBlank()) {
            throw new IllegalArgumentException("Nom obligatoire");
        }
        if (s.getLogin() == null || s.getLogin().isBlank()) {
            throw new IllegalArgumentException("Login obligatoire");
        }
        if (s.getMotDePass() == null || s.getMotDePass().isBlank()) {
            throw new IllegalArgumentException("Mot de passe obligatoire");
        }
        if (s.getSexe() == null) {
            throw new IllegalArgumentException("Sexe obligatoire");
        }
        if (s.getDateNaissance() == null) {
            throw new IllegalArgumentException("Date de naissance obligatoire");
        }
        if (s.getDateRecrutement() == null) {
            throw new IllegalArgumentException("Date de recrutement obligatoire");
        }
        if (s.getNumCNSS() == null || s.getNumCNSS().isBlank()) {
            throw new IllegalArgumentException("Numéro CNSS obligatoire");
        }
        if (s.getCommission() < 0) {
            throw new IllegalArgumentException("Commission invalide");
        }
    }
}


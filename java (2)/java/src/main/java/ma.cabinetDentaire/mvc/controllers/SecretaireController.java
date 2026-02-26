package ma.cabinetDentaire.mvc.controllers;

import ma.cabinetDentaire.entities.Secretaire;
import ma.cabinetDentaire.service.modules.SecretaireService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SecretaireController {

    private final SecretaireService service;

    public SecretaireController(SecretaireService service) {
        this.service = service;
    }

    public void creer(Secretaire s) {
        service.creerSecretaire(s);
    }

    public void modifier(Secretaire s) {
        service.modifierSecretaire(s);
    }

    public void supprimer(Long id) {
        service.supprimerSecretaireParId(id);
    }

    public List<Secretaire> lister() {
        return service.listerSecretaires();
    }

    public Optional<Secretaire> trouverParId(Long id) {
        return service.trouverParId(id);
    }

    // 🔍 RECHERCHE COMME MEDECIN
    public List<Secretaire> rechercherGlobal(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return service.listerSecretaires();
        }

        List<Secretaire> resultats = new ArrayList<>();

        resultats.addAll(service.rechercherParNom(keyword));

        service.trouverParLogin(keyword)
                .ifPresent(s -> { if (!resultats.contains(s)) resultats.add(s); });

        service.trouverParCin(keyword)
                .ifPresent(s -> { if (!resultats.contains(s)) resultats.add(s); });

        try {
            Long id = Long.parseLong(keyword);
            service.trouverParId(id)
                    .ifPresent(s -> { if (!resultats.contains(s)) resultats.add(s); });
        } catch (NumberFormatException ignored) {}

        return resultats;
    }
}

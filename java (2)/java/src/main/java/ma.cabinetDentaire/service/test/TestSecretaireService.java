package ma.cabinetDentaire.service.test;


import ma.cabinetDentaire.entities.Secretaire;
import ma.cabinetDentaire.entities.enums.Sexe;
import ma.cabinetDentaire.repository.modules.Secretaire.SecretaireRepository;
import ma.cabinetDentaire.repository.modules.Secretaire.SecretaireRepositoryImpl;
import ma.cabinetDentaire.service.modules.SecretaireService;

import java.time.LocalDate;
import java.util.Optional;

public class TestSecretaireService {

    public static void main(String[] args) {


        SecretaireRepository secretaireRepository = new SecretaireRepositoryImpl();
        SecretaireService secretaireService = new SecretaireService(secretaireRepository);


        Secretaire s = new Secretaire();

        s.setNom("Secretaire Test");
        s.setLogin("secretaire_" + System.currentTimeMillis());
        s.setEmail("secretaire_" + System.currentTimeMillis() + "@test.com");
        s.setMotDePass("1234");
        s.setSexe(Sexe.Femme);
        s.setDateNaissance(LocalDate.of(1995, 5, 10));
        s.setDateRecrutement(LocalDate.now());
        s.setNumCNSS("CNSS123456");
        s.setCommission(300.0);
        s.setSalaire(8000.0);
        s.setPrime(500.0);
        secretaireService.creerSecretaire(s);
        System.out.println(" Secrétaire créée avec succès");


        Optional<Secretaire> secretaireTrouvee =
                secretaireService.trouverParLogin(s.getLogin());

        if (secretaireTrouvee.isPresent()) {
            Secretaire sec = secretaireTrouvee.get();
            System.out.println(" Secrétaire trouvée : " + sec.getNom());


            sec.setCommission(450.0);
            secretaireService.modifierSecretaire(sec);
            System.out.println(" Commission modifiée");


            secretaireService.supprimerSecretaireParId(sec.getIdUser());
            System.out.println("️ Secrétaire supprimée");
        } else {
            System.out.println(" Secrétaire non trouvée");
        }

        System.out.println(" TEST SECRETAIRE TERMINÉ");
    }
}


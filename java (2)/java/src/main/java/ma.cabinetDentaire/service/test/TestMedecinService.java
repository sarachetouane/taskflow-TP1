package ma.cabinetDentaire.service.test;


import ma.cabinetDentaire.entities.Medecin;
import ma.cabinetDentaire.entities.enums.Sexe;
import ma.cabinetDentaire.repository.modules.Medecin.MedecinRepositoryImpl;
import ma.cabinetDentaire.service.modules.MedecinService;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class TestMedecinService {

    public static void main(String[] args) {


        MedecinService medecinService =
                new MedecinService(new MedecinRepositoryImpl());


        Medecin medecin = new Medecin();
        medecin.setNom("Dr Test");
        medecin.setLogin("medecin_test");
        medecin.setMotDePass("123456");
        medecin.setCin("BB987654");
        medecin.setEmail("medecin@test.com");
        medecin.setSpecialite("Orthodontie");
        medecin.setSexe(Sexe.Femme);
        medecin.setDateNaissance(LocalDate.of(1990, 5, 10));
        medecin.setDateRecrutement(LocalDate.now());
        medecin.setSalaire(8000.0);
        medecin.setPrime(500.0);

        medecinService.creerMedecin(medecin);
        System.out.println(" Médecin créé");


        Optional<Medecin> medecinFromDb =
                medecinService.trouverParLogin("medecin_test");

        medecinFromDb.ifPresentOrElse(
                m -> System.out.println(" Médecin trouvé : " + m),
                () -> System.out.println(" Médecin non trouvé")
        );


        if (medecinFromDb.isPresent()) {
            Medecin m = medecinFromDb.get();
            m.setSpecialite("Chirurgie dentaire");
            medecinService.modifierMedecin(m);
            System.out.println(" Médecin modifié");
        }


        if (medecinFromDb.isPresent()) {
            Long id = medecinFromDb.get().getIdUser();
            medecinService.trouverParId(id)
                    .ifPresent(m ->
                            System.out.println(" Trouvé par ID : " + m)
                    );
        }


        List<Medecin> orthodontistes =
                medecinService.rechercherParSpecialite("Chirurgie dentaire");

        System.out.println("📋 Médecins par spécialité :");
        orthodontistes.forEach(System.out::println);


        List<Medecin> parNom =
                medecinService.rechercherParNom("Dr");

        System.out.println("📋 Médecins par nom :");
        parNom.forEach(System.out::println);


        if (medecinFromDb.isPresent()) {
            Long id = medecinFromDb.get().getIdUser();
            medecinService.supprimerMedecinParId(id);
            System.out.println(" Médecin supprimé");
        }


        Optional<Medecin> deleted =
                medecinService.trouverParLogin("medecin_test");

        if (deleted.isEmpty()) {
            System.out.println(" Suppression confirmée");
        } else {
            System.out.println(" Suppression échouée");
        }
    }
}


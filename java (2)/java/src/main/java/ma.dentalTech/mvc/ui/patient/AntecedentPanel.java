package ma.dentalTech.mvc.ui.patient;
import ma.dentalTech.entities.enums.*;
import ma.dentalTech.mvc.controllers.AntecedentController;
import ma.dentalTech.mvc.controllers.AntecedentController;
import ma.dentalTech.repository.modules.patient.impl.AntecedentRepositoryImpl;
import ma.dentalTech.service.modules.patient.impl.AntecedentServiceImpl;

import java.util.Scanner;

public class AntecedentPanel {

    private final AntecedentController controller;
    private final Scanner sc = new Scanner(System.in);

    public AntecedentPanel(AntecedentController controller) {
        this.controller = controller;
    }

    public void start() {
        int choix;
        do {
            System.out.println("""
                ===== GESTION DES ANTECEDENTS =====
                1. Lister
                2. Ajouter
                3. Modifier
                4. Supprimer
                0. Quitter
                """);
            choix = sc.nextInt();
            sc.nextLine();

            switch (choix) {
                case 1 -> controller.listAntecedents().forEach(System.out::println);
                case 2 -> ajouter();
                case 3 -> modifier();
                case 4 -> supprimer();
            }
        } while (choix != 0);
    }

    private void ajouter() {
        System.out.print("Nom : ");
        String nom = sc.nextLine();

        System.out.print("Categorie (MEDICAL / DENTAIRE / AUTRE) : ");
        CategorieAntecedent cat = CategorieAntecedent.valueOf(sc.nextLine().toUpperCase());

        System.out.print("Niveau Risque (FAIBLE / MOYEN / ELEVE) : ");
        NiveauRisque niveau = NiveauRisque.valueOf(sc.nextLine().toUpperCase());

        controller.addAntecedent(nom, cat, niveau);
    }

    private void modifier() {
        System.out.print("ID : ");
        Long id = sc.nextLong(); sc.nextLine();

        System.out.print("Nom : ");
        String nom = sc.nextLine();

        System.out.print("Categorie : ");
        CategorieAntecedent cat = CategorieAntecedent.valueOf(sc.nextLine().toUpperCase());

        System.out.print("Niveau Risque : ");
        NiveauRisque niveau = NiveauRisque.valueOf(sc.nextLine().toUpperCase());

        controller.updateAntecedent(id, nom, cat, niveau);
    }

    private void supprimer() {
        System.out.print("ID : ");
        Long id = sc.nextLong();
        controller.deleteAntecedent(id);
    }
}



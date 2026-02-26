package ma.cabinetDentaire.mvc.controllers;

import ma.cabinetDentaire.entities.Admin;
import ma.cabinetDentaire.mvc.ui.admin.AdminPanel;
import ma.cabinetDentaire.service.modules.AdminService;

import java.util.List;
import java.util.Optional;

public class AdminController {

    private final AdminPanel view;
    private final AdminService service;

    public AdminController(AdminPanel view, AdminService service) {
        this.view = view;
        this.service = service;
        initController();
    }

    private void initController() {
        chargerAdmins();
        view.getBtnAjouter().addActionListener(e -> ajouterAdmin());
        view.getBtnModifier().addActionListener(e -> modifierAdmin());
        view.getBtnSupprimer().addActionListener(e -> supprimerAdmin());
        view.getBtnActualiser().addActionListener(e -> chargerAdmins());
        view.getBtnRecherche().addActionListener(e -> rechercherAdmins());
    }

    private void ajouterAdmin() {
        service.creerAdmin(view.getAdminFromForm());
        chargerAdmins();
        view.clearForm();
    }


    private void modifierAdmin() {
        service.modifierAdmin(view.getAdminFromForm());
        chargerAdmins();
    }

    private void rechercherAdmins() {

        String keyword = view.getRechercheText();

        if (keyword == null || keyword.isBlank()) {
            chargerAdmins();
            return;
        }


        if (keyword.matches("\\d+")) {
            Long id = Long.parseLong(keyword);
            service.trouverParId(id)
                    .ifPresentOrElse(
                            admin -> view.setAdmins(List.of(admin)),
                            () -> view.setAdmins(List.of())
                    );
            return;
        }


        if (keyword.contains("@")) {
            view.setAdmins(service.rechercherParNomOuEmail(keyword));
            return;
        }


        if (keyword.length() >= 5 && keyword.matches("[A-Za-z0-9]+")) {
            service.trouverParCin(keyword)
                    .ifPresentOrElse(
                            admin -> view.setAdmins(List.of(admin)),
                            () -> view.setAdmins(List.of())
                    );
            return;
        }


        service.trouverParLogin(keyword)
                .ifPresentOrElse(
                        admin -> view.setAdmins(List.of(admin)),
                        () -> view.setAdmins(
                                service.rechercherParNomOuEmail(keyword)
                        )
                );
    }



    private void supprimerAdmin() {
        Long id = view.getSelectedAdminId();
        if (id != null) {
            service.supprimerAdminParId(id);
            chargerAdmins();
        }
    }

    private void chargerAdmins() {
        view.setAdmins(service.listerAdmins());
    }
}


package ma.cabinetDentaire.service.test;


import ma.cabinetDentaire.entities.Admin;
import ma.cabinetDentaire.repository.modules.Admin.AdminRepositoryImpl;
import ma.cabinetDentaire.service.modules.AdminService;

import java.util.Optional;

public class TestAdminService {

    public static void main(String[] args) {


        AdminService adminService =
                new AdminService(new AdminRepositoryImpl());


        Admin admin = new Admin();
        admin.setNom("Admin Test");
        admin.setLogin("admin_test");
        admin.setMotDePass("123456");
        admin.setCin("AA123456");
        admin.setEmail("admin@test.com");

        adminService.creerAdmin(admin);
        System.out.println(" Admin créé");


        Optional<Admin> adminFromDb =
                adminService.trouverParLogin("admin_test");

        adminFromDb.ifPresentOrElse(
                a -> System.out.println(" Admin trouvé : " + a),
                () -> System.out.println(" Admin non trouvé")
        );


        if (adminFromDb.isPresent()) {
            Admin a = adminFromDb.get();
            a.setNom("Admin Modifié");
            adminService.modifierAdmin(a);
            System.out.println(" Admin modifié");
        }


        if (adminFromDb.isPresent()) {
            Long id = adminFromDb.get().getIdUser();
            adminService.trouverParId(id)
                    .ifPresent(a ->
                            System.out.println(" Trouvé par ID : " + a)
                    );
        }


        if (adminFromDb.isPresent()) {
            Long id = adminFromDb.get().getIdUser();
            adminService.supprimerAdminParId(id);
            System.out.println("Admin supprimé");
        }


        Optional<Admin> deleted =
                adminService.trouverParLogin("admin_test");

        if (deleted.isEmpty()) {
            System.out.println(" Suppression confirmée");
        } else {
            System.out.println("Suppression échouée");
        }
    }
}


package ma.cabinetDentaire.repository.test;



import ma.cabinetDentaire.entities.*;
import ma.cabinetDentaire.entities.enums.*;
import ma.cabinetDentaire.repository.modules.Admin.AdminRepositoryImpl;
import ma.cabinetDentaire.repository.modules.Medecin.MedecinRepositoryImpl;
import ma.cabinetDentaire.repository.modules.Secretaire.SecretaireRepositoryImpl;
import ma.cabinetDentaire.repository.modules.Notification.NotificationRepositoryImpl;
import ma.cabinetDentaire.repository.modules.Role.RoleRepositoryImpl;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class TestRepo {

    public static void main(String[] args) {

        System.out.println("========== TEST ADMIN ==========");
        testAdmin();

        System.out.println("\n========== TEST MEDECIN ==========");
        testMedecin();

        System.out.println("\n========== TEST SECRETAIRE ==========");
        testSecretaire();

        System.out.println("\n========== TEST NOTIFICATION ==========");
        testNotification();

        System.out.println("\n========== TEST ROLE ==========");
        testRole();
    }

    /* ================= ADMIN ================= */

    private static void testAdmin() {
        AdminRepositoryImpl repo = new AdminRepositoryImpl();

        Admin admin = new Admin();
        admin.setNom("Admin Test");
        admin.setEmail("admin@test.com");
        admin.setAdresse("Rabat");
        admin.setCin("AA1111");
        admin.setTel("0600000000");
        admin.setSexe(Sexe.Femme);
        admin.setLogin("adminTest");
        admin.setMotDePass("1234");
        admin.setDateNaissance(LocalDate.of(1995, 1, 1));

        // INSERT
        repo.create(admin);
        System.out.println("Admin inséré : " + admin.getIdUser());

        // FIND
        repo.findById(admin.getIdUser())
                .ifPresent(a -> System.out.println("Admin trouvé : " + a.getNom()));

        // UPDATE
        admin.setNom("Admin Modifié");
        repo.update(admin);
        System.out.println("Admin mis à jour");

        // DELETE
        repo.delete(admin);
        System.out.println("Admin supprimé");
    }

    /* ================= MEDECIN ================= */

    private static void testMedecin() {
        MedecinRepositoryImpl repo = new MedecinRepositoryImpl();

        Medecin m = new Medecin();
        m.setNom("Dr Test");
        m.setEmail("med@test.com");
        m.setAdresse("Casa");
        m.setCin("BB2222");
        m.setTel("0611111111");
        m.setSexe(Sexe.Homme);
        m.setLogin("medTest");
        m.setMotDePass("1234");
        m.setDateNaissance(LocalDate.of(1985, 5, 10));
        m.setSalaire(10000.00);
        m.setPrime(2000.00);
        m.setDateRecrutement(LocalDate.now());
        m.setSoldeConge(10);
        m.setSpecialite("Dentiste");

        // INSERT
        repo.create(m);
        System.out.println("Médecin inséré : " + m.getIdUser());

        // FIND
        repo.findById(m.getIdUser())
                .ifPresent(md -> System.out.println("Médecin trouvé : " + md.getNom()));

        // UPDATE
        m.setSpecialite("Orthodontiste");
        repo.update(m);
        System.out.println("Médecin mis à jour");

        // DELETE
        repo.delete(m);
        System.out.println("Médecin supprimé");
    }

    /* ================= SECRETAIRE ================= */

    private static void testSecretaire() {
        SecretaireRepositoryImpl repo = new SecretaireRepositoryImpl();

        Secretaire s = new Secretaire();
        s.setNom("Sec Test");
        s.setEmail("sec@test.com");
        s.setAdresse("Tanger");
        s.setCin("CC3333");
        s.setTel("0622222222");
        s.setSexe(Sexe.Femme);
        s.setLogin("secTest");
        s.setMotDePass("1234");
        s.setDateNaissance(LocalDate.of(1998, 3, 15));
        s.setSalaire(5000.00);
        s.setPrime(500.00);
        s.setDateRecrutement(LocalDate.now());
        s.setSoldeConge(15);
        s.setNumCNSS("CNSS123");
        s.setCommission(5.5);

        // INSERT
        repo.create(s);
        System.out.println("Secrétaire insérée : " + s.getIdUser());

        // FIND
        repo.findById(s.getIdUser())
                .ifPresent(sec -> System.out.println("Secrétaire trouvée : " + sec.getNom()));

        // UPDATE
        s.setCommission(7.0);
        repo.update(s);
        System.out.println("Secrétaire mise à jour");

        // DELETE
        repo.delete(s);
        System.out.println("Secrétaire supprimée");
    }

    /* ================= NOTIFICATION ================= */

    private static void testNotification() {
        NotificationRepositoryImpl repo = new NotificationRepositoryImpl();

        Notification n = new Notification(
                null,
                TitreNotif.ALERTE,
                "Test notification",
                LocalDate.now(),
                LocalTime.now(),
                TypeNotif.SYSTEM,
                PrioriteNotif.ELEVEE
        );

        // INSERT
        repo.create(n);
        System.out.println("Notification insérée");

        // FIND ALL
        List<Notification> list = repo.findAll();
        System.out.println("Nombre notifications : " + list.size());

        // UPDATE (sur la première)
        if (!list.isEmpty()) {
            Notification first = list.get(0);
            first.setMessage("Message modifié");
            repo.update(first);
            System.out.println("Notification mise à jour");

            // DELETE
            repo.delete(first);
            System.out.println("Notification supprimée");
        }
    }

    /* ================= ROLE ================= */

    private static void testRole() {
        RoleRepositoryImpl repo = new RoleRepositoryImpl();

        Long idRole = 1L; // ADMIN par exemple

        // ADD PRIVILEGE
        repo.addPrivilegeToRole(idRole, "CREATE_USER");
        System.out.println("Privilège ajouté");

        // FIND PRIVILEGES
        List<String> privileges = repo.findPrivilegesByRoleId(idRole);
        System.out.println("Privilèges du rôle : " + privileges);

        // REMOVE PRIVILEGE
        repo.removePrivilegeFromRole(idRole, "CREATE_USER");
        System.out.println("Privilège supprimé");
    }
}

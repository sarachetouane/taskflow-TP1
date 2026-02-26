package ma.cabinetDentaire.service.modules;

import ma.cabinetDentaire.entities.Admin;
import ma.cabinetDentaire.repository.modules.Admin.AdminRepository;

import java.util.List;
import java.util.Optional;

public class AdminService {

    private final AdminRepository adminRepository;


    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }


    public void creerAdmin(Admin admin) {
        verifierAdmin(admin);
        adminRepository.create(admin);
    }


    public void modifierAdmin(Admin admin) {
        if (admin.getIdUser() == null) {
            throw new IllegalArgumentException("ID admin requis pour la modification");
        }
        verifierAdmin(admin);
        adminRepository.update(admin);
    }


    public void supprimerAdmin(Admin admin) {
        adminRepository.delete(admin);
    }

    public void supprimerAdminParId(Long id) {
        adminRepository.deleteById(id);
    }


    public Optional<Admin> trouverParId(Long id) {
        return adminRepository.findById(id);
    }

    public Optional<Admin> trouverParLogin(String login) {
        return adminRepository.findByLogin(login);
    }

    public Optional<Admin> trouverParCin(String cin) {
        return adminRepository.findByCin(cin);
    }

    public List<Admin> listerAdmins() {
        return adminRepository.findAll();
    }

    public List<Admin> rechercherParNomOuEmail(String keyword) {
        return adminRepository.findAllByNomContaining(keyword);
    }


    private void verifierAdmin(Admin admin) {
        if (admin == null) {
            throw new IllegalArgumentException("Admin ne peut pas être null");
        }
        if (admin.getNom() == null || admin.getNom().isBlank()) {
            throw new IllegalArgumentException("Nom obligatoire");
        }
        if (admin.getLogin() == null || admin.getLogin().isBlank()) {
            throw new IllegalArgumentException("Login obligatoire");
        }
        if (admin.getMotDePass() == null || admin.getMotDePass().isBlank()) {
            throw new IllegalArgumentException("Mot de passe obligatoire");
        }
    }
}

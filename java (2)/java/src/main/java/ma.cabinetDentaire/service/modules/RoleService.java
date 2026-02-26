package ma.cabinetDentaire.service.modules;


import ma.cabinetDentaire.entities.enums.Libelle;
import ma.cabinetDentaire.repository.modules.Role.RoleRepository;
import ma.cabinetDentaire.repository.modules.Role.RoleRepositoryImpl;

import java.util.List;

public class RoleService {

    private final RoleRepository roleRepository;


    public RoleService() {
        this.roleRepository = new RoleRepositoryImpl();
    }


    public List<String> getPrivilegesByUserId(Long userId) {

        Libelle role = roleRepository.findRoleByUserId(userId);

        if (role == null) {
            throw new IllegalArgumentException("Rôle introuvable pour l'utilisateur");
        }

        Long roleId = switch (role) {
            case MEDECIN -> 1L;
            case SECRETAIRE -> 2L;
            case ADMIN -> 3L;
        };

        return roleRepository.findPrivilegesByRoleId(roleId);
    }


    public List<String> getPrivilegesByRoleId(Long roleId) {
        return roleRepository.findPrivilegesByRoleId(roleId);
    }

    public void addPrivilege(Long roleId, String privilege) {


        List<String> existingPrivileges =
                roleRepository.findPrivilegesByRoleId(roleId);

        if (existingPrivileges.contains(privilege)) {
            throw new IllegalArgumentException(
                    "Le privilège existe déjà pour ce rôle"
            );
        }

        roleRepository.addPrivilegeToRole(roleId, privilege);
    }

    public void removePrivilege(Long roleId, String privilege) {


        List<String> existingPrivileges =
                roleRepository.findPrivilegesByRoleId(roleId);

        if (!existingPrivileges.contains(privilege)) {
            throw new IllegalArgumentException(
                    "Le privilège n'existe pas pour ce rôle"
            );
        }

        roleRepository.removePrivilegeFromRole(roleId, privilege);
    }

    public Long getRoleIdByUserId(Long userId) {
        return roleRepository.findRoleIdByUserId(userId);
    }

}


package ma.cabinetDentaire.mvc.controllers;


import ma.cabinetDentaire.service.modules.RoleService;

import java.util.List;

public class RolePrivilegeController {

    private final RoleService roleService;

    public RolePrivilegeController() {
        this.roleService = new RoleService();
    }

    public List<String> chargerPrivileges(Long roleId) {
        return roleService.getPrivilegesByRoleId(roleId);
    }

    public void ajouterPrivilege(Long roleId, String privilege) {
        roleService.addPrivilege(roleId, privilege);
    }

    public void supprimerPrivilege(Long roleId, String privilege) {
        roleService.removePrivilege(roleId, privilege);
    }
}


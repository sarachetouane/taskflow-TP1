package ma.cabinetDentaire.repository.modules.Role;
import ma.cabinetDentaire.entities.enums.Libelle;

import java.util.List;

public interface RoleRepository {

    public Libelle findRoleByUserId(Long userId);
    List<String> findPrivilegesByRoleId(Long roleId);
    void addPrivilegeToRole(Long roleId, String privilege);
    void removePrivilegeFromRole(Long roleId, String privilege);
    Long findRoleIdByUserId(Long userId);




}


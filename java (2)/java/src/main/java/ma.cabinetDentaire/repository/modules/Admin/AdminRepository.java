package ma.cabinetDentaire.repository.modules.Admin;



import ma.cabinetDentaire.entities.Admin;
import ma.cabinetDentaire.repository.common.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface AdminRepository extends CrudRepository<Admin, Long> {

    Optional<Admin> findByLogin(String login);
    Optional<Admin> findByCin(String cin);
    List<Admin> findAllByNomContaining(String nom);
}


package ma.cabinetDentaire.repository.modules.Medecin;


import ma.cabinetDentaire.entities.Admin;
import ma.cabinetDentaire.entities.Medecin;
import ma.cabinetDentaire.repository.common.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface MedecinRepository extends CrudRepository<Medecin, Long> {

    Optional<Medecin> findByLogin(String login);
    Optional<Medecin> findByCin(String cin);
    List<Medecin> findAllBySpecialite(String specialite);
    List<Medecin> findAllByNomContaining(String nom);
}


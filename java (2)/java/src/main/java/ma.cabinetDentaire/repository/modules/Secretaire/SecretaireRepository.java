package ma.cabinetDentaire.repository.modules.Secretaire;

import ma.cabinetDentaire.entities.Secretaire;
import ma.cabinetDentaire.repository.common.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface SecretaireRepository extends CrudRepository<Secretaire, Long> {

    Optional<Secretaire> findByLogin(String login);

    Optional<Secretaire> findByCin(String cin);

    List<Secretaire> findAllByNomContaining(String nom);

}

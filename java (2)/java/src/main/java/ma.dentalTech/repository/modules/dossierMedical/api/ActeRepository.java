package ma.dentalTech.repository.modules.dossierMedical.api;

import ma.dentalTech.entities.dossierMedical.Acte;
import ma.dentalTech.repository.common.CrudRepository;
import java.util.List;

public interface ActeRepository extends CrudRepository<Acte, Long> {
    List<Acte> findByCategorie(String categorie);
    List<Acte> findByLibelleContaining(String libelle);
}
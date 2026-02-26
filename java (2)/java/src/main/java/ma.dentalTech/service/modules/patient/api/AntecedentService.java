package ma.dentalTech.service.modules.patient.api;

import ma.dentalTech.entities.patient.Antecedent;
import ma.dentalTech.entities.patient.Patient;
import ma.dentalTech.entities.enums.*;

import java.util.List;
import java.util.Optional;

public interface AntecedentService {

    List<Antecedent> getAll();
    Antecedent getById(Long id);

    void create(Antecedent antecedent);
    void update(Antecedent antecedent);
    void deleteById(Long id);

    Optional<Antecedent> getByNom(String nom);
    List<Antecedent> getByCategorie(CategorieAntecedent categorie);
    List<Antecedent> getByNiveauRisque(NiveauRisque niveau);

    List<Patient> getPatientsHavingAntecedent(Long antecedentId);
}

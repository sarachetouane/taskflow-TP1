package ma.dentalTech.service.modules.patient.impl;

import ma.dentalTech.entities.patient.Antecedent;
import ma.dentalTech.entities.patient.Patient;
import ma.dentalTech.entities.enums.*;
import ma.dentalTech.repository.modules.patient.api.AntecedentRepository;
import ma.dentalTech.service.modules.patient.api.AntecedentService;


import java.util.List;
import java.util.Optional;

public class AntecedentServiceImpl implements AntecedentService {

    private final AntecedentRepository repository;

    public AntecedentServiceImpl(AntecedentRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Antecedent> getAll() {
        return repository.findAll();
    }

    @Override
    public Antecedent getById(Long id) {
        return repository.findById(id);
    }

    @Override
    public void create(Antecedent antecedent) {
        if (antecedent == null)
            throw new IllegalArgumentException("Antecedent null");

        repository.create(antecedent);
    }

    @Override
    public void update(Antecedent antecedent) {
        if (antecedent == null || antecedent.getId() == null)
            throw new IllegalArgumentException("Antecedent invalide");

        repository.update(antecedent);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Optional<Antecedent> getByNom(String nom) {
        return repository.findByNom(nom);
    }

    @Override
    public List<Antecedent> getByCategorie(CategorieAntecedent categorie) {
        return repository.findByCategorie(categorie);
    }

    @Override
    public List<Antecedent> getByNiveauRisque(NiveauRisque niveau) {
        return repository.findByNiveauRisque(niveau);
    }

    @Override
    public List<Patient> getPatientsHavingAntecedent(Long antecedentId) {
        return repository.getPatientsHavingAntecedent(antecedentId);
    }
}


package ma.dentalTech.service.modules.dossierMedicale.impl;

import ma.dentalTech.entities.dossierMedical.Acte;
import ma.dentalTech.repository.modules.dossierMedical.api.ActeRepository;
import ma.dentalTech.repository.modules.dossierMedical.impl.ActeRepositoryImpl;
import ma.dentalTech.service.modules.dossierMedicale.api.ActeService;
import java.util.List;

public class ActeServiceImpl implements ActeService {
    private final ActeRepository acteRepository = new ActeRepositoryImpl();

    @Override
    public List<Acte> getAllActes() {
        return acteRepository.findAll();
    }

    @Override
    public Acte getActeById(Long id) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        return acteRepository.findById(id);
    }

    @Override
    public void createActe(Acte acte) {
        if (acte == null) throw new IllegalArgumentException("L'acte ne peut pas être null");
        validateActe(acte);
        acteRepository.create(acte);
    }

    @Override
    public void updateActe(Acte acte) {
        if (acte == null || acte.getId() == null)
            throw new IllegalArgumentException("L'acte et son ID ne peuvent pas être null");
        validateActe(acte);
        acteRepository.update(acte);
    }

    @Override
    public void deleteActe(Long id) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        acteRepository.deleteById(id);
    }

    @Override
    public List<Acte> getActesByCategorie(String categorie) {
        if (categorie == null || categorie.trim().isEmpty())
            return getAllActes();
        return acteRepository.findByCategorie(categorie);
    }

    @Override
    public List<Acte> searchActesByLibelle(String libelle) {
        if (libelle == null || libelle.trim().isEmpty())
            return getAllActes();
        return acteRepository.findByLibelleContaining(libelle);
    }

    private void validateActe(Acte acte) {
        if (acte.getLibelle() == null || acte.getLibelle().trim().isEmpty())
            throw new IllegalArgumentException("Le libellé est requis");
        if (acte.getPrixDeBase() == null || acte.getPrixDeBase() <= 0)
            throw new IllegalArgumentException("Le prix de base doit être positif");
    }
}
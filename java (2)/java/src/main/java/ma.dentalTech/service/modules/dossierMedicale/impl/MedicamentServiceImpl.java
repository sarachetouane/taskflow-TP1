package ma.dentalTech.service.modules.dossierMedicale.impl;


import ma.dentalTech.entities.dossierMedical.Medicament;
import ma.dentalTech.repository.modules.dossierMedical.api.MedicamentRepo;
import ma.dentalTech.repository.modules.dossierMedical.impl.MedicamentRepoImpl;
import ma.dentalTech.service.modules.dossierMedicale.api.MedicamentService;
import java.util.List;
import java.util.stream.Collectors;

public class MedicamentServiceImpl implements MedicamentService {
    private final MedicamentRepo medicamentRepository = new MedicamentRepoImpl();

    @Override
    public List<Medicament> getAllMedicaments() {
        return medicamentRepository.findAll();
    }

    @Override
    public Medicament getMedicamentById(Long id) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        Medicament medicament = medicamentRepository.findById(id);
        if (medicament == null) throw new RuntimeException("Médicament non trouvé avec l'ID: " + id);
        return medicament;
    }

    @Override
    public void createMedicament(Medicament medicament) {
        if (medicament == null) throw new IllegalArgumentException("Le médicament ne peut pas être null");
        validateMedicament(medicament);
        medicamentRepository.create(medicament);
    }

    @Override
    public void updateMedicament(Medicament medicament) {
        if (medicament == null || medicament.getId() == null)
            throw new IllegalArgumentException("Le médicament et son ID ne peuvent pas être null");
        validateMedicament(medicament);
        medicamentRepository.update(medicament);
    }

    @Override
    public void deleteMedicament(Long id) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        medicamentRepository.deleteById(id);
    }

    @Override
    public List<Medicament> searchMedicamentsByNom(String nom) {
        if (nom == null || nom.trim().isEmpty())
            return getAllMedicaments();
        return medicamentRepository.findByNomContaining(nom);
    }

    @Override
    public List<Medicament> getMedicamentsByType(String type) {
        if (type == null || type.trim().isEmpty())
            throw new IllegalArgumentException("Le type ne peut pas être vide");
        return medicamentRepository.findByTypeMed(type);
    }

    @Override
    public List<Medicament> getMedicamentsByForme(String forme) {
        if (forme == null || forme.trim().isEmpty())
            throw new IllegalArgumentException("La forme ne peut pas être vide");
        return medicamentRepository.findByForme(forme);
    }

    @Override
    public List<Medicament> getMedicamentsEnRupture() {
        return medicamentRepository.findMedicamentsEnRupture();
    }

    @Override
    public void updateStock(Long id, Integer quantite) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        if (quantite == null || quantite <= 0)
            throw new IllegalArgumentException("La quantité doit être positive");

        Medicament medicament = getMedicamentById(id);
        int nouveauStock = medicament.getStock() != null ? medicament.getStock() - quantite : -quantite;

        if (nouveauStock < 0) {
            throw new RuntimeException("Stock insuffisant pour le médicament: " + medicament.getNom());
        }

        medicamentRepository.updateStock(id, quantite);
    }

    private void validateMedicament(Medicament medicament) {
        if (medicament.getNom() == null || medicament.getNom().trim().isEmpty())
            throw new IllegalArgumentException("Le nom du médicament est requis");
        if (medicament.getPrixUnitaire() == null || medicament.getPrixUnitaire() <= 0)
            throw new IllegalArgumentException("Le prix unitaire doit être positif");
        if (medicament.getRemboursable() == null)
            throw new IllegalArgumentException("Le champ remboursable est requis");
    }
}
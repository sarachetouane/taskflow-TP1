package ma.dentalTech.service.modules.dossierMedicale.impl;

import ma.dentalTech.entities.dossierMedical.Facture;
import ma.dentalTech.repository.modules.facturation.api.FactureRepo;
import ma.dentalTech.repository.modules.facturation.impl.FactureRepositoryImpl;
import ma.dentalTech.service.modules.dossierMedicale.api.FactureService;
import java.time.LocalDate;
import java.util.List;

public class FactureServiceImpl implements FactureService {
    private final FactureRepo factureRepository = new FactureRepositoryImpl();

    @Override
    public List<Facture> getAllFactures() {
        return factureRepository.findAll();
    }

    @Override
    public Facture getFactureById(Long id) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        Facture facture = factureRepository.findById(id);
        if (facture == null) throw new RuntimeException("Facture non trouvée avec l'ID: " + id);
        return facture;
    }

    @Override
    public void createFacture(Facture facture) {
        if (facture == null) throw new IllegalArgumentException("La facture ne peut pas être null");
        validateFacture(facture);
        factureRepository.create(facture);
    }

    @Override
    public void updateFacture(Facture facture) {
        if (facture == null || facture.getId() == null)
            throw new IllegalArgumentException("La facture et son ID ne peuvent pas être null");
        validateFacture(facture);
        factureRepository.update(facture);
    }

    @Override
    public void deleteFacture(Long id) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        factureRepository.deleteById(id);
    }

    @Override
    public List<Facture> getFacturesByDossierMedical(Long dossierMedicalId) {
        if (dossierMedicalId == null) throw new IllegalArgumentException("L'ID du dossier médical ne peut pas être null");
        return factureRepository.findByDossierMedicalId(dossierMedicalId);
    }

    @Override
    public List<Facture> getFacturesByStatut(String statut) {
        if (statut == null || statut.trim().isEmpty())
            throw new IllegalArgumentException("Le statut ne peut pas être vide");
        return factureRepository.findByStatut(statut);
    }

    @Override
    public List<Facture> getFacturesByDateRange(LocalDate start, LocalDate end) {
        if (start == null || end == null)
            throw new IllegalArgumentException("Les dates de début et fin ne peuvent pas être null");
        if (end.isBefore(start))
            throw new IllegalArgumentException("La date de fin doit être après la date de début");
        return factureRepository.findByDateFactureBetween(start, end);
    }

    @Override
    public Double calculateTotalFactures() {
        List<Facture> factures = getAllFactures();
        return factures.stream()
                .mapToDouble(Facture::getTotalFacture)
                .sum();
    }

    private void validateFacture(Facture facture) {
        if (facture.getTotalFacture() == null || facture.getTotalFacture() < 0)
            throw new IllegalArgumentException("Le total de la facture doit être positif ou nul");
        if (facture.getTotalPaye() == null || facture.getTotalPaye() < 0)
            throw new IllegalArgumentException("Le total payé doit être positif ou nul");
        if (facture.getReste() == null || facture.getReste() < 0)
            throw new IllegalArgumentException("Le reste à payer doit être positif ou nul");
        if (facture.getStatut() == null || facture.getStatut().trim().isEmpty())
            throw new IllegalArgumentException("Le statut est requis");
        if (facture.getDateFacture() == null)
            throw new IllegalArgumentException("La date de facturation est requise");
        if (facture.getDossierMedicalId() == null)
            throw new IllegalArgumentException("L'ID du dossier médical est requis");

        // Validation des montants
        if (Math.abs(facture.getTotalFacture() - (facture.getTotalPaye() + facture.getReste())) > 0.01)
            throw new IllegalArgumentException("Incohérence dans les montants: total ≠ payé + reste");
    }
}
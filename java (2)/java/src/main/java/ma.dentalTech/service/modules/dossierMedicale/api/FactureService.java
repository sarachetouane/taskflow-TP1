package ma.dentalTech.service.modules.dossierMedicale.api;


import ma.dentalTech.entities.dossierMedical.Facture;
import java.time.LocalDate;
import java.util.List;

public interface FactureService {
    List<Facture> getAllFactures();
    Facture getFactureById(Long id);
    void createFacture(Facture facture);
    void updateFacture(Facture facture);
    void deleteFacture(Long id);
    List<Facture> getFacturesByDossierMedical(Long dossierMedicalId);
    List<Facture> getFacturesByStatut(String statut);
    List<Facture> getFacturesByDateRange(LocalDate start, LocalDate end);
    Double calculateTotalFactures();
}
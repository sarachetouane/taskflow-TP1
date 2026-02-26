package ma.dentalTech.repository.modules.facturation.api;

import ma.dentalTech.entities.dossierMedical.Facture;
import ma.dentalTech.repository.common.CrudRepository;
import java.time.LocalDate;
import java.util.List;

public interface FactureRepo extends CrudRepository<Facture, Long> {
    List<Facture> findByDossierMedicalId(Long dossierMedicalId);
    List<Facture> findByStatut(String statut);
    List<Facture> findByDateFactureBetween(LocalDate start, LocalDate end);
}
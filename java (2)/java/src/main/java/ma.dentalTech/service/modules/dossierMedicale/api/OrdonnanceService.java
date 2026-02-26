package ma.dentalTech.service.modules.dossierMedicale.api;



import ma.dentalTech.entities.dossierMedical.Ordonnance;
import java.time.LocalDate;
import java.util.List;

public interface OrdonnanceService {
    List<Ordonnance> getAllOrdonnances();
    Ordonnance getOrdonnanceById(Long id);
    void createOrdonnance(Ordonnance ordonnance);
    void updateOrdonnance(Ordonnance ordonnance);
    void deleteOrdonnance(Long id);
    List<Ordonnance> getOrdonnancesByDossierMedical(Long dossierMedicalId);
    List<Ordonnance> getOrdonnancesByConsultation(Long consultationId);
    List<Ordonnance> getOrdonnancesByDate(LocalDate date);
}
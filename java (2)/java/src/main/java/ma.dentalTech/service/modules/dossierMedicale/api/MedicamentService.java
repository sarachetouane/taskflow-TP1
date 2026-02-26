package ma.dentalTech.service.modules.dossierMedicale.api;


import ma.dentalTech.entities.dossierMedical.Medicament;
import java.util.List;

public interface MedicamentService {
    List<Medicament> getAllMedicaments();
    Medicament getMedicamentById(Long id);
    void createMedicament(Medicament medicament);
    void updateMedicament(Medicament medicament);
    void deleteMedicament(Long id);
    List<Medicament> searchMedicamentsByNom(String nom);
    List<Medicament> getMedicamentsByType(String type);
    List<Medicament> getMedicamentsByForme(String forme);
    List<Medicament> getMedicamentsEnRupture();
    void updateStock(Long id, Integer quantite);
}
package ma.dentalTech.service.modules.dossierMedicale.api;
import ma.dentalTech.entities.dossierMedical.Acte;
import java.util.List;

public interface ActeService {
    List<Acte> getAllActes();
    Acte getActeById(Long id);
    void createActe(Acte acte);
    void updateActe(Acte acte);
    void deleteActe(Long id);
    List<Acte> getActesByCategorie(String categorie);
    List<Acte> searchActesByLibelle(String libelle);
}
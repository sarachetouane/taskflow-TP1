package ma.dentalTech.entities.patient;

import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.dentalTech.entities.base.BaseEntity;
import ma.dentalTech.entities.enums.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Antecedent extends BaseEntity {

    private String nom;
    private CategorieAntecedent categorie;
    private NiveauRisque niveauRisque;

    private List<Patient> patients = new ArrayList<>();

    // Ajouter les getters et setters manquants
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public CategorieAntecedent getCategorie() {
        return categorie;
    }
    
    public void setCategorie(CategorieAntecedent categorie) {
        this.categorie = categorie;
    }
    
    public NiveauRisque getNiveauRisque() {
        return niveauRisque;
    }
    
    public void setNiveauRisque(NiveauRisque niveauRisque) {
        this.niveauRisque = niveauRisque;
    }
    
    public List<Patient> getPatients() {
        return patients;
    }

    @Override
    public String toString() {
        return """
        Antecedent {
          id = %d,
          nom = '%s',
          categorie = %s,
          niveauRisque = %s,
          patientsCount = %d
        }
        """.formatted(
                id,
                nom,
                categorie,
                niveauRisque,
                patients == null ? 0 : patients.size()
        );
    }
}


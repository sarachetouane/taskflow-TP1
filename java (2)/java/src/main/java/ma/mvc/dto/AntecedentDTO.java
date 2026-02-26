package ma.mvc.dto;

import ma.entities.enums.NiveauDeRisque;

public class AntecedentDTO {
    private String nom;
    private String categorie;
    private NiveauDeRisque risque;

    public AntecedentDTO(String nom, String categorie, NiveauDeRisque risque) {
        this.nom = nom;
        this.categorie = categorie;
        this.risque = risque;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public void setRisque(NiveauDeRisque risque) {
        this.risque = risque;
    }

    public String getNom() { return nom; }
    public String getCategorie() { return categorie; }
    public NiveauDeRisque getRisque() { return risque; }
}

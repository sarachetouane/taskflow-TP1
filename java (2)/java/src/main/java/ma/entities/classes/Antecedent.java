package ma.entities.classes;

import ma.entities.enums.NiveauDeRisque;


public class Antecedent {
    private Long id_Antecedent ;
    private String nom ;
    private String categorie ;
    private NiveauDeRisque niveauDeRisque;

    public Antecedent(NiveauDeRisque niveauDeRisque, Long id_Antecedent, String nom, String categorie) {
        this.niveauDeRisque = niveauDeRisque;
        this.id_Antecedent = id_Antecedent;
        this.nom = nom;
        this.categorie = categorie;
    }

    public Antecedent() {

    }

    public Long getId_Antecedent() {
        return id_Antecedent;
    }

    public void setId_Antecedent(Long id_Antecedent) {
        this.id_Antecedent = id_Antecedent;
    }

    public String getCategorie() {
        return categorie;
    }

    public Antecedent(Long id_Antecedent, String nom, String categorie, NiveauDeRisque niveauDeRisque) {
        this.id_Antecedent = id_Antecedent;
        this.nom = nom;
        this.categorie = categorie;
        this.niveauDeRisque = niveauDeRisque;
    }

    public void setCategorie(String categorie) {
        this.categorie = categorie;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public NiveauDeRisque getNiveauDeRisque() {
        return niveauDeRisque;
    }

    public void setNiveauDeRisque(NiveauDeRisque niveauDeRisque) {
        this.niveauDeRisque = niveauDeRisque;
    }

    @Override
    public String toString() {
        return
                "nom='" + nom + '\''
                 ;
    }

    public void setRisque(NiveauDeRisque niveauDeRisque) {
        this.niveauDeRisque = niveauDeRisque ;
    }



}

package ma.dentalTech.entities.dossierMedical;


import ma.dentalTech.entities.base.BaseEntity;

public class Medicament extends BaseEntity {

    private Long idMdc;
    private String nom;
    private String laboratoire;
    private String type;
    private String forme;
    private Boolean remboursable;
    private Double prixUnitaire;
    private String description;
    private String dosage;
    private Integer stock;


    public Medicament(Long idMdc, String nom, String laboratoire, String type,
                      String forme, Boolean remboursable,
                      Double prixUnitaire, String description) {
        this.idMdc = idMdc;
        this.nom = nom;
        this.laboratoire = laboratoire;
        this.type = type;
        this.forme = forme;
        this.remboursable = remboursable;
        this.prixUnitaire = prixUnitaire;
        this.description = description;
    }

    public Medicament() {

    }

    public Long getIdMdc() {
        return idMdc;
    }

    public void setIdMdc(Long idMdc) {
        this.idMdc = idMdc;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getLaboratoire() {
        return laboratoire;
    }

    public void setLaboratoire(String laboratoire) {
        this.laboratoire = laboratoire;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getForme() {
        return forme;
    }

    public void setForme(String forme) {
        this.forme = forme;
    }

    public Boolean getRemboursable() {
        return remboursable;
    }

    public void setRemboursable(Boolean remboursable) {
        this.remboursable = remboursable;
    }

    public Double getPrixUnitaire() {
        return prixUnitaire;
    }

    public void setPrixUnitaire(Double prixUnitaire) {
        this.prixUnitaire = prixUnitaire;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }
    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

}

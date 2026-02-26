package ma.entities.classes;

public class Medicament {
    private long idMedicament;
    private String nom;
    private String laboratoire;
    private String typeMed;
    private String forme;
    private boolean remboursable;
    private double prixUnitaire;
    private String description;

    public Medicament() {}

    public Medicament(long idMedicament, String nom, String laboratoire, String typeMed, String forme, boolean remboursable, double prixUnitaire, String description) {
        this.idMedicament = idMedicament;
        this.nom = nom;
        this.laboratoire = laboratoire;
        this.typeMed = typeMed;
        this.forme = forme;
        this.remboursable = remboursable;
        this.prixUnitaire = prixUnitaire;
        this.description = description;
    }

    public long getIdMedicament() { return idMedicament; }
    public void setIdMedicament(long idMedicament) { this.idMedicament = idMedicament; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getLaboratoire() { return laboratoire; }
    public void setLaboratoire(String laboratoire) { this.laboratoire = laboratoire; }
    public String getTypeMed() { return typeMed; }
    public void setTypeMed(String typeMed) { this.typeMed = typeMed; }
    public String getForme() { return forme; }
    public void setForme(String forme) { this.forme = forme; }
    public boolean isRemboursable() { return remboursable; }
    public void setRemboursable(boolean remboursable) { this.remboursable = remboursable; }
    public double getPrixUnitaire() { return prixUnitaire; }
    public void setPrixUnitaire(double prixUnitaire) { this.prixUnitaire = prixUnitaire; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}

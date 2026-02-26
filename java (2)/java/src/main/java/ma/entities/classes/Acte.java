package ma.entities.classes;

public class Acte {
    private long idActe;
    private String libelle;
    private String categorie;
    private double prixBase;

    public Acte() {}

    public Acte(long idActe, String libelle, String categorie, double prixBase) {
        this.idActe = idActe;
        this.libelle = libelle;
        this.categorie = categorie;
        this.prixBase = prixBase;
    }

    public long getIdActe() { return idActe; }
    public void setIdActe(long idActe) { this.idActe = idActe; }
    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
    public String getCategorie() { return categorie; }
    public void setCategorie(String categorie) { this.categorie = categorie; }
    public double getPrixBase() { return prixBase; }
    public void setPrixBase(double prixBase) { this.prixBase = prixBase; }
}

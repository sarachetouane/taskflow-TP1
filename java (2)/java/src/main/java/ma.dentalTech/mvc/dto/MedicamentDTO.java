package ma.dentalTech.mvc.dto;

public class MedicamentDTO {

    private Long id;
    private String nom;
    private String dosage;
    private String forme;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDosage() { return dosage; }
    public void setDosage(String dosage) { this.dosage = dosage; }

    public String getForme() { return forme; }
    public void setForme(String forme) { this.forme = forme; }
}

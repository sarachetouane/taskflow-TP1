package ma.dentalTech.entities.dossierMedical;

import ma.dentalTech.entities.base.BaseEntity;

public class Prescription extends BaseEntity {
    private Integer quantite;
    private String frequence;
    private Integer dureeEnJours; // Corriger: dureeEnJours (pas dureeHours)
    private Ordonnance ordonnance; // Relation avec Ordonnance
    private Medicament medicament; // Relation avec Medicament

    // Supprimer idPr car hérité de BaseEntity
    // Supprimer ordonnanceId et medicamentId car on utilise les relations

    public Prescription() {}

    public Prescription(Integer quantite, String frequence,
                        Integer dureeEnJours, Ordonnance ordonnance,
                        Medicament medicament) {
        this.quantite = quantite;
        this.frequence = frequence;
        this.dureeEnJours = dureeEnJours;
        this.ordonnance = ordonnance;
        this.medicament = medicament;
    }

    // Getters et Setters
    public Integer getQuantite() { return quantite; }
    public void setQuantite(Integer quantite) { this.quantite = quantite; }

    public String getFrequence() { return frequence; }
    public void setFrequence(String frequence) { this.frequence = frequence; }

    public Integer getDureeEnJours() { return dureeEnJours; }
    public void setDureeEnJours(Integer dureeEnJours) { this.dureeEnJours = dureeEnJours; }

    public Ordonnance getOrdonnance() { return ordonnance; }
    public void setOrdonnance(Ordonnance ordonnance) { this.ordonnance = ordonnance; }

    public Medicament getMedicament() { return medicament; }
    public void setMedicament(Medicament medicament) { this.medicament = medicament; }
}
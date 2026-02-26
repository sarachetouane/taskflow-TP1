package ma.dentalTech.entities.dossierMedical;

import ma.dentalTech.entities.base.BaseEntity;

public class SituationFinanciere extends BaseEntity {
    private Double totalDesActes;
    private Double totalPaye;
    private Double reste; // "Reset" dans le diagramme, probablement "reste" ou "solde"
    private String statut;
    private String environnement; // "environn" dans le diagramme
    private DossierMedical dossierMedical;

    // Supprimer idSF car hérité de BaseEntity
    // Supprimer dossierMedicalId car on utilise la relation

    public SituationFinanciere() {}

    public SituationFinanciere(Double totalDesActes, Double totalPaye,
                               Double reste, String statut,
                               String environnement, DossierMedical dossierMedical) {
        this.totalDesActes = totalDesActes;
        this.totalPaye = totalPaye;
        this.reste = reste;
        this.statut = statut;
        this.environnement = environnement;
        this.dossierMedical = dossierMedical;
    }

    // Getters et Setters
    public Double getTotalDesActes() { return totalDesActes; }
    public void setTotalDesActes(Double totalDesActes) { this.totalDesActes = totalDesActes; }

    public Double getTotalPaye() { return totalPaye; }
    public void setTotalPaye(Double totalPaye) { this.totalPaye = totalPaye; }

    public Double getReste() { return reste; }
    public void setReste(Double reste) { this.reste = reste; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getEnvironnement() { return environnement; }
    public void setEnvironnement(String environnement) { this.environnement = environnement; }

    public DossierMedical getDossierMedical() { return dossierMedical; }
    public void setDossierMedical(DossierMedical dossierMedical) { this.dossierMedical = dossierMedical; }
}
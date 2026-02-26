package ma.dentalTech.entities.dossierMedical;


import ma.dentalTech.entities.base.BaseEntity;

import java.time.LocalDateTime;

public class Facture  extends BaseEntity {

    private Long idFacture;
    private Double totalFacture;
    private Double totalPaye;
    private Double reste;
    private String statut;
    private LocalDateTime dateFacture;
    private Long dossierMedicalId;

    public Facture() {}

    public Facture(Long idFacture, Double totalFacture, Double totalPaye,
                   Double reste, String statut,
                   LocalDateTime dateFacture, Long dossierMedicalId) {
        this.idFacture = idFacture;
        this.totalFacture = totalFacture;
        this.totalPaye = totalPaye;
        this.reste = reste;
        this.statut = statut;
        this.dateFacture = dateFacture;
        this.dossierMedicalId = dossierMedicalId;
    }

    public Long getIdFacture() { return idFacture; }
    public void setIdFacture(Long idFacture) { this.idFacture = idFacture; }

    public Double getTotalFacture() { return totalFacture; }
    public void setTotalFacture(Double totalFacture) { this.totalFacture = totalFacture; }

    public Double getTotalPaye() { return totalPaye; }
    public void setTotalPaye(Double totalPaye) { this.totalPaye = totalPaye; }

    public Double getReste() { return reste; }
    public void setReste(Double reste) { this.reste = reste; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public LocalDateTime getDateFacture() { return dateFacture; }
    public void setDateFacture(LocalDateTime dateFacture) { this.dateFacture = dateFacture; }

    public Long getDossierMedicalId() { return dossierMedicalId; }
    public void setDossierMedicalId(Long dossierMedicalId) {
        this.dossierMedicalId = dossierMedicalId;
    }
}

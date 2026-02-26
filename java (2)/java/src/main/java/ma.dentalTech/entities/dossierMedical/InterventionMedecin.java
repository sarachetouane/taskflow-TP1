package ma.dentalTech.entities.dossierMedical;

import ma.dentalTech.entities.base.BaseEntity;

public class InterventionMedecin extends BaseEntity {

    private Long idIM;
    private Double prixDePatient;
    private Integer numDent;
    private Long consultationId;
    private Long acteId;

    public InterventionMedecin() {}

    public InterventionMedecin(Long idIM, Double prixDePatient,
                               Integer numDent, Long consultationId, Long acteId) {
        this.idIM = idIM;
        this.prixDePatient = prixDePatient;
        this.numDent = numDent;
        this.consultationId = consultationId;
        this.acteId = acteId;
    }

    public Long getIdIM() { return idIM; }
    public void setIdIM(Long idIM) { this.idIM = idIM; }

    public Double getprixDePatient() { return prixDePatient; }
    public void setprixDePatient(Double prixPatient) { this.prixDePatient = prixPatient; }

    public Integer getNumDent() { return numDent; }
    public void setNumDent(Integer numDent) { this.numDent = numDent; }

    public Long getConsultationId() { return consultationId; }
    public void setConsultationId(Long consultationId) { this.consultationId = consultationId; }

    public Long getActeId() { return acteId; }
    public void setActeId(Long acteId) { this.acteId = acteId; }
}

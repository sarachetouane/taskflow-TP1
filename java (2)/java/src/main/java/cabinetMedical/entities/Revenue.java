package cabinetMedical.entities;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Revenue {
    
    private Long idRevenue;
    private String libelle;
    private String description;
    private BigDecimal montant;
    private LocalDate dateRevenue;
    private String typeRevenue; // CONSULTATION, ACTE, PRODUIT, AUTRE
    private String source; // PATIENT, ASSURANCE, AUTRE
    private Integer idPatient;
    private Long idFacture;
    private Long idCabinet;
    private Boolean paye;
    private LocalDate datePaiement;

    public Revenue() {}

    public Revenue(Long idRevenue, String libelle, String description, BigDecimal montant,
                 LocalDate dateRevenue, String typeRevenue, String source,
                 Integer idPatient, Long idFacture, Long idCabinet,
                 Boolean paye, LocalDate datePaiement) {
        this.idRevenue = idRevenue;
        this.libelle = libelle;
        this.description = description;
        this.montant = montant;
        this.dateRevenue = dateRevenue;
        this.typeRevenue = typeRevenue;
        this.source = source;
        this.idPatient = idPatient;
        this.idFacture = idFacture;
        this.idCabinet = idCabinet;
        this.paye = paye;
        this.datePaiement = datePaiement;
    }

    // Getters and Setters
    public Long getIdRevenue() {
        return idRevenue;
    }

    public void setIdRevenue(Long idRevenue) {
        this.idRevenue = idRevenue;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getMontant() {
        return montant;
    }

    public void setMontant(BigDecimal montant) {
        this.montant = montant;
    }

    public LocalDate getDateRevenue() {
        return dateRevenue;
    }

    public void setDateRevenue(LocalDate dateRevenue) {
        this.dateRevenue = dateRevenue;
    }

    public String getTypeRevenue() {
        return typeRevenue;
    }

    public void setTypeRevenue(String typeRevenue) {
        this.typeRevenue = typeRevenue;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public Integer getIdPatient() {
        return idPatient;
    }

    public void setIdPatient(Integer idPatient) {
        this.idPatient = idPatient;
    }

    public Long getIdFacture() {
        return idFacture;
    }

    public void setIdFacture(Long idFacture) {
        this.idFacture = idFacture;
    }

    public Long getIdCabinet() {
        return idCabinet;
    }

    public void setIdCabinet(Long idCabinet) {
        this.idCabinet = idCabinet;
    }

    public Boolean getPaye() {
        return paye;
    }

    public void setPaye(Boolean paye) {
        this.paye = paye;
    }

    public LocalDate getDatePaiement() {
        return datePaiement;
    }

    public void setDatePaiement(LocalDate datePaiement) {
        this.datePaiement = datePaiement;
    }

    @Override
    public String toString() {
        return "Revenue{" +
                "idRevenue=" + idRevenue +
                ", libelle='" + libelle + '\'' +
                ", description='" + description + '\'' +
                ", montant=" + montant +
                ", dateRevenue=" + dateRevenue +
                ", typeRevenue='" + typeRevenue + '\'' +
                ", source='" + source + '\'' +
                ", idPatient=" + idPatient +
                ", idFacture=" + idFacture +
                ", idCabinet=" + idCabinet +
                ", paye=" + paye +
                ", datePaiement=" + datePaiement +
                '}';
    }
}

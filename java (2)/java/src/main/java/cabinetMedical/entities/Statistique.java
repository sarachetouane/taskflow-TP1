package cabinetMedical.entities;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Statistique {
    
    private Long idStatistique;
    private LocalDate periodeDebut;
    private LocalDate periodeFin;
    private BigDecimal totalRevenues;
    private BigDecimal totalCharges;
    private BigDecimal beneficeNet;
    private Integer nombrePatients;
    private Integer nombreConsultations;
    private Integer nombreActes;
    private BigDecimal revenuMoyenParPatient;
    private Long idCabinet;
    private String typePeriode; // JOUR, MOIS, ANNEE

    public Statistique() {}

    public Statistique(Long idStatistique, LocalDate periodeDebut, LocalDate periodeFin,
                    BigDecimal totalRevenues, BigDecimal totalCharges, BigDecimal beneficeNet,
                    Integer nombrePatients, Integer nombreConsultations, Integer nombreActes,
                    BigDecimal revenuMoyenParPatient, Long idCabinet, String typePeriode) {
        this.idStatistique = idStatistique;
        this.periodeDebut = periodeDebut;
        this.periodeFin = periodeFin;
        this.totalRevenues = totalRevenues;
        this.totalCharges = totalCharges;
        this.beneficeNet = beneficeNet;
        this.nombrePatients = nombrePatients;
        this.nombreConsultations = nombreConsultations;
        this.nombreActes = nombreActes;
        this.revenuMoyenParPatient = revenuMoyenParPatient;
        this.idCabinet = idCabinet;
        this.typePeriode = typePeriode;
    }

    // Getters and Setters
    public Long getIdStatistique() {
        return idStatistique;
    }

    public void setIdStatistique(Long idStatistique) {
        this.idStatistique = idStatistique;
    }

    public LocalDate getPeriodeDebut() {
        return periodeDebut;
    }

    public void setPeriodeDebut(LocalDate periodeDebut) {
        this.periodeDebut = periodeDebut;
    }

    public LocalDate getPeriodeFin() {
        return periodeFin;
    }

    public void setPeriodeFin(LocalDate periodeFin) {
        this.periodeFin = periodeFin;
    }

    public BigDecimal getTotalRevenues() {
        return totalRevenues;
    }

    public void setTotalRevenues(BigDecimal totalRevenues) {
        this.totalRevenues = totalRevenues;
    }

    public BigDecimal getTotalCharges() {
        return totalCharges;
    }

    public void setTotalCharges(BigDecimal totalCharges) {
        this.totalCharges = totalCharges;
    }

    public BigDecimal getBeneficeNet() {
        return beneficeNet;
    }

    public void setBeneficeNet(BigDecimal beneficeNet) {
        this.beneficeNet = beneficeNet;
    }

    public Integer getNombrePatients() {
        return nombrePatients;
    }

    public void setNombrePatients(Integer nombrePatients) {
        this.nombrePatients = nombrePatients;
    }

    public Integer getNombreConsultations() {
        return nombreConsultations;
    }

    public void setNombreConsultations(Integer nombreConsultations) {
        this.nombreConsultations = nombreConsultations;
    }

    public Integer getNombreActes() {
        return nombreActes;
    }

    public void setNombreActes(Integer nombreActes) {
        this.nombreActes = nombreActes;
    }

    public BigDecimal getRevenuMoyenParPatient() {
        return revenuMoyenParPatient;
    }

    public void setRevenuMoyenParPatient(BigDecimal revenuMoyenParPatient) {
        this.revenuMoyenParPatient = revenuMoyenParPatient;
    }

    public Long getIdCabinet() {
        return idCabinet;
    }

    public void setIdCabinet(Long idCabinet) {
        this.idCabinet = idCabinet;
    }

    public String getTypePeriode() {
        return typePeriode;
    }

    public void setTypePeriode(String typePeriode) {
        this.typePeriode = typePeriode;
    }

    @Override
    public String toString() {
        return "Statistique{" +
                "idStatistique=" + idStatistique +
                ", periodeDebut=" + periodeDebut +
                ", periodeFin=" + periodeFin +
                ", totalRevenues=" + totalRevenues +
                ", totalCharges=" + totalCharges +
                ", beneficeNet=" + beneficeNet +
                ", nombrePatients=" + nombrePatients +
                ", nombreConsultations=" + nombreConsultations +
                ", nombreActes=" + nombreActes +
                ", revenuMoyenParPatient=" + revenuMoyenParPatient +
                ", idCabinet=" + idCabinet +
                ", typePeriode='" + typePeriode + '\'' +
                '}';
    }
}

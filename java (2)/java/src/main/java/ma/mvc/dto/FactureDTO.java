package ma.mvc.dto;

import java.time.LocalDateTime;

public class FactureDTO {
    private Long idFacture;
    private Double totaleFacture;
    private Double totalePaye;
    private Double reste;
    private String statut;
    private LocalDateTime dateFacture;
    private Long idDM;

    public FactureDTO() {}

    public FactureDTO(Long idFacture, Double totaleFacture, Double totalePaye, String statut, LocalDateTime dateFacture, Long idDM) {
        this.idFacture = idFacture;
        this.totaleFacture = totaleFacture;
        this.totalePaye = totalePaye;
        this.reste = (totaleFacture != null && totalePaye != null) ? totaleFacture - totalePaye : null;
        this.statut = statut;
        this.dateFacture = dateFacture;
        this.idDM = idDM;
    }

    public FactureDTO(Long idFacture, Double totaleFacture, Double totalePaye, Double reste, String statut, LocalDateTime dateFacture, Long idDM) {
        this.idFacture = idFacture;
        this.totaleFacture = totaleFacture;
        this.totalePaye = totalePaye;
        this.reste = reste;
        this.statut = statut;
        this.dateFacture = dateFacture;
        this.idDM = idDM;
    }

    // --- Getters & Setters ---
    public Long getIdFacture() { return idFacture; }
    public void setIdFacture(Long idFacture) { this.idFacture = idFacture; }

    public Double getTotaleFacture() { return totaleFacture; }
    public void setTotaleFacture(Double totaleFacture) { this.totaleFacture = totaleFacture; }

    public Double getTotalePaye() { return totalePaye; }
    public void setTotalePaye(Double totalePaye) { this.totalePaye = totalePaye; }

    public Double getReste() { return reste; }
    public void setReste(Double reste) { this.reste = reste; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public LocalDateTime getDateFacture() { return dateFacture; }
    public void setDateFacture(LocalDateTime dateFacture) { this.dateFacture = dateFacture; }

    public Long getIdDM() { return idDM; }
    public void setIdDM(Long idDM) { this.idDM = idDM; }

    public void setNote(String s) {
    }
}

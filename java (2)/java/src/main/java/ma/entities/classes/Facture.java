package ma.entities.classes;
import java.time.LocalDateTime;

public class Facture {
    private Long idFacture;
    private double totaleFacture;
    private double totalePaye;
    private double reste;
    private String statut;
    private LocalDateTime dateFacture;
    private Long idDM;

    public Facture() {}

    public Facture(Long idFacture, double totaleFacture, double totalePaye, double reste, String statut, LocalDateTime dateFacture, Long idDM) {
        this.idFacture = idFacture;
        this.totaleFacture = totaleFacture;
        this.totalePaye = totalePaye;
        this.reste = reste;
        this.statut = statut;
        this.dateFacture = dateFacture;
        this.idDM = idDM;
    }

    public Facture(Long idFacture, double totaleFacture, double totalePaye, String statut, LocalDateTime dateFacture, Long idDM) {
    }

    public Long getIdFacture() { return idFacture; }
    public void setIdFacture(Long idFacture) { this.idFacture = idFacture; }
    public double getTotaleFacture() { return totaleFacture; }
    public void setTotaleFacture(double totaleFacture) { this.totaleFacture = totaleFacture; }
    public double getTotalePaye() { return totalePaye; }
    public void setTotalePaye(double totalePaye) { this.totalePaye = totalePaye; }
    public double getReste() { return reste; }
    public void setReste(double reste) { this.reste = reste; }
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
    public LocalDateTime getDateFacture() { return dateFacture; }
    public void setDateFacture(LocalDateTime dateFacture) { this.dateFacture = dateFacture; }
    public Long getIdDM() { return idDM; }
    public void setIdDM(Long idDM) { this.idDM = idDM; }
}

package ma.entities.classes;
public class SituationFinanciere {
    private long idSF;
    private double totaleDesActes;
    private double totalePaye;
    private double credit;
    private String statut;
    private String enPromo;
    private long idFacture;

    public SituationFinanciere() {}

    public SituationFinanciere(long idSF, double totaleDesActes, double totalePaye, double credit, String statut, String enPromo, long idFacture) {
        this.idSF = idSF;
        this.totaleDesActes = totaleDesActes;
        this.totalePaye = totalePaye;
        this.credit = credit;
        this.statut = statut;
        this.enPromo = enPromo;
        this.idFacture = idFacture;
    }

    public long getIdSF() { return idSF; }
    public void setIdSF(long idSF) { this.idSF = idSF; }
    public double getTotaleDesActes() { return totaleDesActes; }
    public void setTotaleDesActes(double totaleDesActes) { this.totaleDesActes = totaleDesActes; }
    public double getTotalePaye() { return totalePaye; }
    public void setTotalePaye(double totalePaye) { this.totalePaye = totalePaye; }
    public double getCredit() { return credit; }
    public void setCredit(double credit) { this.credit = credit; }
    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
    public String getEnPromo() { return enPromo; }
    public void setEnPromo(String enPromo) { this.enPromo = enPromo; }
    public long getIdFacture() { return idFacture; }
    public void setIdFacture(long idFacture) { this.idFacture = idFacture; }
}

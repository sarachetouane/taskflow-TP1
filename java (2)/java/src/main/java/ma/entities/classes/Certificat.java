package ma.entities.classes;


import java.time.LocalDate;

public class Certificat {
    private long idCertif;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private int duree;
    private String noteMedecin;
    private long idDM;

    public Certificat() {}

    public Certificat(long idCertif, LocalDate dateDebut, LocalDate dateFin, int duree, String noteMedecin, long idDM) {
        this.idCertif = idCertif;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.duree = duree;
        this.noteMedecin = noteMedecin;
        this.idDM = idDM;
    }

    public long getIdCertif() { return idCertif; }
    public void setIdCertif(long idCertif) { this.idCertif = idCertif; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
    public int getDuree() { return duree; }
    public void setDuree(int duree) { this.duree = duree; }
    public String getNoteMedecin() { return noteMedecin; }
    public void setNoteMedecin(String noteMedecin) { this.noteMedecin = noteMedecin; }
    public long getIdDM() { return idDM; }
    public void setIdDM(long idDM) { this.idDM = idDM; }
}

package ma.entities.classes;

import java.time.LocalDate;

public class Ordonnance {
    private long idOrd;
    private LocalDate dateOrd;
    private long idDM;

    public Ordonnance() {}

    public Ordonnance(long idOrd, LocalDate dateOrd, long idDM) {
        this.idOrd = idOrd;
        this.dateOrd = dateOrd;
        this.idDM = idDM;
    }

    public long getIdOrd() { return idOrd; }
    public void setIdOrd(long idOrd) { this.idOrd = idOrd; }
    public LocalDate getDateOrd() { return dateOrd; }
    public void setDateOrd(LocalDate dateOrd) { this.dateOrd = dateOrd; }
    public long getIdDM() { return idDM; }
    public void setIdDM(long idDM) { this.idDM = idDM; }
}

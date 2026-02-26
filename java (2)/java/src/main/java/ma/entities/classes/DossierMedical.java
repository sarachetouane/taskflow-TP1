package ma.entities.classes;
import java.time.LocalDate;
public class DossierMedical {
    private long idDM;
    private LocalDate dateCreation;
    private long idPatient;

    public DossierMedical() {}

    public DossierMedical(long idDM, LocalDate dateCreation, long idPatient) {
        this.idDM = idDM;
        this.dateCreation = dateCreation;
        this.idPatient = idPatient;
    }

    public long getIdDM() { return idDM; }
    public void setIdDM(long idDM) { this.idDM = idDM; }
    public LocalDate getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDate dateCreation) { this.dateCreation = dateCreation; }
    public long getIdPatient() { return idPatient; }
    public void setIdPatient(long idPatient) { this.idPatient = idPatient; }
}

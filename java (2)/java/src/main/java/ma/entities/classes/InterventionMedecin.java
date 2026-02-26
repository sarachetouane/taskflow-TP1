package ma.entities.classes;

public class InterventionMedecin {
    private long idIM;
    private double prixPatient;
    private int numDent;
    private long idConsultation;
    private long idActe;

    public InterventionMedecin() {}

    public InterventionMedecin(long idIM, double prixPatient, int numDent, long idConsultation, long idActe) {
        this.idIM = idIM;
        this.prixPatient = prixPatient;
        this.numDent = numDent;
        this.idConsultation = idConsultation;
        this.idActe = idActe;
    }

    public long getIdIM() { return idIM; }
    public void setIdIM(long idIM) { this.idIM = idIM; }
    public double getPrixPatient() { return prixPatient; }
    public void setPrixPatient(double prixPatient) { this.prixPatient = prixPatient; }
    public int getNumDent() { return numDent; }
    public void setNumDent(int numDent) { this.numDent = numDent; }
    public long getIdConsultation() { return idConsultation; }
    public void setIdConsultation(long idConsultation) { this.idConsultation = idConsultation; }
    public long getIdActe() { return idActe; }
    public void setIdActe(long idActe) { this.idActe = idActe; }
}

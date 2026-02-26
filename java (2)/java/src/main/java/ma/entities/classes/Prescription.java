package ma.entities.classes;

public class Prescription {
    private long idPrescription;
    private int quantite;
    private String frequence;
    private int dureeEnJours;
    private long idOrd;
    private long idMedicament;

    public Prescription() {}

    public Prescription(long idPrescription, int quantite, String frequence, int dureeEnJours, long idOrd, long idMedicament) {
        this.idPrescription = idPrescription;
        this.quantite = quantite;
        this.frequence = frequence;
        this.dureeEnJours = dureeEnJours;
        this.idOrd = idOrd;
        this.idMedicament = idMedicament;
    }

    public long getIdPrescription() { return idPrescription; }
    public void setIdPrescription(long idPrescription) { this.idPrescription = idPrescription; }
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }
    public String getFrequence() { return frequence; }
    public void setFrequence(String frequence) { this.frequence = frequence; }
    public int getDureeEnJours() { return dureeEnJours; }
    public void setDureeEnJours(int dureeEnJours) { this.dureeEnJours = dureeEnJours; }
    public long getIdOrd() { return idOrd; }
    public void setIdOrd(long idOrd) { this.idOrd = idOrd; }
    public long getIdMedicament() { return idMedicament; }
    public void setIdMedicament(long idMedicament) { this.idMedicament = idMedicament; }
}

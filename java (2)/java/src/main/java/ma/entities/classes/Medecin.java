package ma.entities.classes;
public class Medecin {
    private Long idMedecin;

    private String specialite;
    private String agendaMensuel;

    public Medecin(Long idMedecin, String specialite, String agendaMensuel) {
        this.idMedecin = idMedecin;
        this.specialite = specialite;
        this.agendaMensuel = agendaMensuel;
    }

    public Long getIdMedecin() {
        return idMedecin;
    }

    public void setIdMedecin(Long idMedecin) {
        this.idMedecin = idMedecin;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public String getAgendaMensuel() {
        return agendaMensuel;
    }

    public void setAgendaMensuel(String agendaMensuel) {
        this.agendaMensuel = agendaMensuel;
    }

    public Medecin() {
    }
}







package ma.dentalTech.entities.users;

import java.time.LocalDate;
import ma.dentalTech.entities.agenda.AgendaMensuel;

/**
 * Entité représentant un médecin dentiste.
 */
public class Medecin extends Staff {

    private String specialite;
    private AgendaMensuel agendaMensuel;

    public Medecin() {
        super();
    }

    public Medecin(Double salaire, Double prime, LocalDate dateRecrutement, Integer soldeCongé, String specialite, AgendaMensuel agendaMensuel) {
        super(salaire, prime, dateRecrutement, soldeCongé);
        this.specialite = specialite;
        this.agendaMensuel = agendaMensuel;
    }

    public String getSpecialite() {
        return specialite;
    }

    public void setSpecialite(String specialite) {
        this.specialite = specialite;
    }

    public AgendaMensuel getAgendaMensuel() {
        return agendaMensuel;
    }

    public void setAgendaMensuel(AgendaMensuel agendaMensuel) {
        this.agendaMensuel = agendaMensuel;
    }

    @Override
    public String toString() {
        return """
            Medecin {
                id = %d,
                nom = '%s',
                specialite = '%s'
            }
            """.formatted(getId(), getNom(), specialite);
    }
}

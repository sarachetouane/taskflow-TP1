package ma.mvc.dto;

import ma.entities.enums.Mois;
import java.util.List;

public class AgendaMensuelDTO {
    private Mois mois;
    private List<Integer> joursNonDisponible; // ⚠️ Utilisation de Integer

    public AgendaMensuelDTO() {}

    public AgendaMensuelDTO(Mois mois, List<Integer> joursNonDisponible) {
        this.mois = mois;
        this.joursNonDisponible = joursNonDisponible;
    }

    public Mois getMois() { return mois; }
    public void setMois(Mois mois) { this.mois = mois; }
    public List<Integer> getJoursNonDisponible() { return joursNonDisponible; }
    public void setJoursNonDisponible(List<Integer> joursNonDisponible) { this.joursNonDisponible = joursNonDisponible; }
}

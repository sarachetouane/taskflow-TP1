package ma.dentalTech.entities.users;

import java.time.LocalDate;
import lombok.*;

/**
 * Entité représentant une secrétaire du cabinet.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Secretaire extends Staff {

    private String numCNSS;
    private Double commission;

    @Builder(builderMethodName = "secretaireBuilder")
    public Secretaire(Double salaire, Double prime, LocalDate dateRecrutement, Integer soldeCongé, String numCNSS, Double commission) {
        super(salaire, prime, dateRecrutement, soldeCongé);
        this.numCNSS = numCNSS;
        this.commission = commission;
    }

    public String toString() {
        return """
            Secretaire {
                id = %d,
                nom = '%s',
                numCNSS = '%s',
                commission = %.2f
            }
            """.formatted(getId(), getNom(), numCNSS, commission != null ? commission : 0.0);
    }
    
    // Ajouter les getters manquants pour l'héritage
    @Override
    public String getNom() {
        return super.getNom();
    }
    
    @Override
    public String getEmail() {
        return super.getEmail();
    }
}

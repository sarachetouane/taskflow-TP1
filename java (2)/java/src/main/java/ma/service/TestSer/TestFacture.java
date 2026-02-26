package ma.service.TestSer;

import ma.mvc.dto.FactureDTO;
import ma.service.FactureService;

import java.sql.SQLException;
import java.util.List;

public class TestFacture {
    public static void main(String[] args) throws SQLException {
        FactureService service = new FactureService();

        // Ajouter
        FactureDTO f = new FactureDTO(null, 200.0, 50.0, 0.0, "EN_COURS", null, null);
        f = service.ajouter(f);
        System.out.println("Facture ajoutée: " + f.getIdFacture());

        // Payer
        service.payerFacture(f.getIdFacture(), 150.0);

        // Lister
        List<FactureDTO> list = null;
        try { list = service.consulterTous(); } catch(Exception e){ e.printStackTrace(); }
        System.out.println("All Factures: " + list);

        // Supprimer
        try { service.supprimer(f.getIdFacture()); } catch(Exception e){ e.printStackTrace(); }
        System.out.println("Facture supprimée");
    }
}

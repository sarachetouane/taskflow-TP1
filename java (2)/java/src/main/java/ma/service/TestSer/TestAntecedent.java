package ma.service.TestSer;

import ma.entities.classes.Antecedent;
import ma.entities.enums.NiveauDeRisque;
import ma.service.AntecedentService;

import java.util.List;

public class TestAntecedent {
    public static void main(String[] args) {
        AntecedentService service = new AntecedentService();

        // Ajouter
        Antecedent a = new Antecedent(null, "TestAnt", "Categorie", NiveauDeRisque.MOYEN);
        service.addAntecedent(a);

        // Lister
        List<Antecedent> list = service.getAllAntecedents();
        System.out.println("All Antecedents: " + list);

        // Modifier
        a.setId_Antecedent(list.get(0).getId_Antecedent());
        a.setNom("UpdatedAnt");
        service.updateAntecedent(a);

        // Supprimer
        service.deleteAntecedent(a.getId_Antecedent());
        System.out.println("Deleted Antecedent");
    }
}

package ma.mvc.controllers;

import ma.entities.classes.Antecedent;
import ma.service.AntecedentService;

import java.util.List;

public class AntecedentController {

    private AntecedentService service = new AntecedentService();

    public List<Antecedent> afficherTous() {
        return service.getAllAntecedents();
    }

    public boolean ajouter(Antecedent a) {
        return service.addAntecedent(a);
    }

    public boolean modifier(Antecedent a) {
        return service.updateAntecedent(a);
    }

    public boolean supprimer(Long id) {
        return service.deleteAntecedent(id);
    }
}

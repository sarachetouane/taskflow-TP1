package ma.mvc.controllers;

import ma.mvc.dto.AgendaMensuelDTO;
import ma.service.AgendaMensuelService;
import java.util.List;

public class AgendaMensuelController {

    private final AgendaMensuelService service = new AgendaMensuelService();

    public List<AgendaMensuelDTO> afficherTous() {
        return service.getAll();
    }

    public boolean ajouter(AgendaMensuelDTO dto) {
        return service.add(dto);
    }

    public boolean modifier(AgendaMensuelDTO dto) {
        return service.update(dto);
    }

    public boolean supprimer(String mois) {
        return service.delete(mois);
    }
}

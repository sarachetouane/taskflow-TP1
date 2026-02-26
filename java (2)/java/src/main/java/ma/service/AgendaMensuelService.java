package ma.service;

import ma.entities.classes.AgendaMensuel;
import ma.entities.enums.Mois;
import ma.mvc.dto.AgendaMensuelDTO;
import ma.repository.AgendaMensuelRepository;

import java.util.List;
import java.util.stream.Collectors;

public class AgendaMensuelService {

    private final AgendaMensuelRepository repo = new AgendaMensuelRepository();

    public List<AgendaMensuelDTO> getAll() {
        return repo.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    public List<Integer> getJoursNonDisponibles(int idMedecin, Mois mois) {
        return repo.getJoursNonDisponibles(idMedecin, mois.name());
    }

    public boolean add(AgendaMensuelDTO dto) {
        return repo.save(toEntity(dto));
    }

    public boolean update(AgendaMensuelDTO dto) {
        return repo.update(toEntity(dto));
    }

    public boolean delete(String mois) {
        return repo.deleteEnum(mois);
    }

    private AgendaMensuelDTO toDTO(AgendaMensuel agenda) {
        return new AgendaMensuelDTO(agenda.getMois(), agenda.getJoursNonDisponible());
    }

    private AgendaMensuel toEntity(AgendaMensuelDTO dto) {
        return new AgendaMensuel(dto.getMois(), dto.getJoursNonDisponible());
    }
}

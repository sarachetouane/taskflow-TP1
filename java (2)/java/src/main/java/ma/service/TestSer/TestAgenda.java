package ma.service.TestSer;

import ma.entities.enums.Mois;
import ma.mvc.dto.AgendaMensuelDTO;
import ma.service.AgendaMensuelService;

import java.util.List;

public class TestAgenda {
    public static void main(String[] args) {
        AgendaMensuelService agendaService = new AgendaMensuelService();

        // ajouter un agenda
        AgendaMensuelDTO agendaDto = new AgendaMensuelDTO(Mois.JANVIER, List.of(1,2,3));
        System.out.println("Add Agenda: " + agendaService.add(agendaDto));

        // lister tous
        System.out.println("All Agenda: " + agendaService.getAll());

        // mettre à jour
        agendaDto.setJoursNonDisponible(List.of(1,2,3,4));
        System.out.println("Update Agenda: " + agendaService.update(agendaDto));

        // Obtenir jours non disponibles
        System.out.println("Jours non dispo: " + agendaService.getJoursNonDisponibles(1, Mois.JANVIER));

        // Supprimer
        System.out.println("Delete Agenda: " + agendaService.delete("JANVIER"));
    }
}

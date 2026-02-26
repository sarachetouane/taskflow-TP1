package ma.service;

import ma.entities.classes.RDV;
import ma.entities.classes.Patient;
import ma.entities.classes.Medecin;
import ma.entities.enums.Mois;
import ma.mvc.dto.RendezVousDTO;
import ma.repository.RendezvousRepository;
import ma.repository.RendezvousRepositoryImpl;

import javax.swing.*;
import java.util.List;
import java.util.stream.Collectors;

public class RendezvousService {
    private final AgendaMensuelService agendaService = new AgendaMensuelService();
    private static final int MAX_RDV_PAR_JOUR = 2;

    private final RendezvousRepository repo = new RendezvousRepositoryImpl();

    public List<RendezVousDTO> getAllRdv() {
        return repo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
    }
    public List<RendezVousDTO> getAllRdvcan() {
        return repo.findAllcan().stream().map(this::toDTO).collect(Collectors.toList());

    }
    public boolean addRdv(RendezVousDTO dto) {
        if (!isJourDisponible(dto)) {
            System.out.println("Le médecin n'est pas disponible ce jour !");
            return false;
        }
        return repo.add(toEntity(dto));
    }
    public boolean isJourSature(RendezVousDTO dto) {

        int total = repo.countRdvByMedecinAndDate(
                dto.getIdMedecin(),
                dto.getDateRdv()
        );

        if (total >= MAX_RDV_PAR_JOUR) {
            System.out.println(
                    "Le jour " + dto.getDateRdv() + " est saturé (" + total + " RDV)"
            );
            return true;
        }
        return false;
    }

    public boolean updateRdv(RendezVousDTO dto) {
        if (!isJourDisponible(dto)) {
            System.out.println("Le médecin n'est pas disponible ce jour !");
            return false;
        }
        return repo.update(toEntity(dto));
    }
    public boolean isJourDisponible(RendezVousDTO dto) {

        if (dto == null || dto.getDateRdv() == null || dto.getIdMedecin() == null) {
            return false;
        }

        int jour = dto.getDateRdv().getDayOfMonth();
        int idMedecin = dto.getIdMedecin().intValue();

        Mois mois = convertirMois(dto.getDateRdv().getMonth());

        List<Integer> joursNonDispo =
                agendaService.getJoursNonDisponibles(idMedecin, mois);

        if (joursNonDispo == null || joursNonDispo.isEmpty()) {
            return true; // aucun jour bloqué
        }

        return !joursNonDispo.contains(jour);
    }
    private Mois convertirMois(java.time.Month month) {
        return switch (month) {
            case JANUARY -> Mois.JANVIER;
            case FEBRUARY -> Mois.FEVRIER;
            case MARCH -> Mois.MARS;
            case APRIL -> Mois.AVRIL;
            case MAY -> Mois.MAI;
            case JUNE -> Mois.JUIN;
            case JULY -> Mois.JUILLET;
            case AUGUST -> Mois.AOUT;
            case SEPTEMBER -> Mois.SEPTEMBRE;
            case OCTOBER -> Mois.OCTOBRE;
            case NOVEMBER -> Mois.NOVEMBRE;
            case DECEMBER -> Mois.DECEMBRE;
        };

    }



    public boolean cancelRdv(Long id) { return repo.cancel(id); }

    public RendezVousDTO getRdvById(Long id) {
        RDV rdv = repo.findById(id);
        return rdv != null ? toDTO(rdv) : null;
    }

    private RDV toEntity(RendezVousDTO dto) {
        Patient p = new Patient(); p.setIdPatient(dto.getIdPatient());
        Medecin m = new Medecin(); m.setIdMedecin(dto.getIdMedecin());
        RDV rdv = new RDV(dto.getDateRdv(), dto.getHeure(), dto.getNoteMedecin(),
                dto.getMotif(), dto.getStatut(), m, p);
        rdv.setIdRDV(dto.getIdRDV());
        return rdv;
    }

    private RendezVousDTO toDTO(RDV rdv) {
        return new RendezVousDTO(rdv.getIdRDV(), rdv.getDateRdv(), rdv.getHeure(),
                rdv.getMotif(), rdv.getNoteMedecin(), rdv.getStatut(),
                rdv.getMedecin().getIdMedecin(), rdv.getPatient().getIdPatient());
    }



}

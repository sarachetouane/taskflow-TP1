package ma.service.TestSer;

import ma.mvc.dto.RendezVousDTO;
import ma.service.RendezvousService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class TestRendezvous {
    public static void main(String[] args) {
        RendezvousService service = new RendezvousService();

        //  AJOUTER UN RDV
        RendezVousDTO rdv1 = new RendezVousDTO(
                null,
                LocalDate.now(),
                LocalTime.of(10, 0),
                "MotifTest1",
                "NoteTest1",
                "Prévu",
                1L, // idMedecin
                1L  // idPatient
        );
        System.out.println("Add RDV1: " + service.addRdv(rdv1));

        //  AJOUTER UN AUTRE RDV LE MEME JOUR
        RendezVousDTO rdv2 = new RendezVousDTO(
                null,
                LocalDate.now(),
                LocalTime.of(11, 0),
                "MotifTest2",
                "NoteTest2",
                "Prévu",
                1L,
                1L
        );
        System.out.println("Add RDV2: " + service.addRdv(rdv2));

        //  AJOUTER UN TROISIEME RDV LE MEME JOUR
        RendezVousDTO rdv3 = new RendezVousDTO(
                null,
                LocalDate.now(),
                LocalTime.of(12, 0),
                "MotifTest3",
                "NoteTest3",
                "Prévu",
                1L,
                1L
        );
        System.out.println("Add RDV3 (saturation): " + service.addRdv(rdv3));

        //  LISTER TOUS LES RDV ---
        List<RendezVousDTO> rdvs = service.getAllRdv();
        System.out.println("All RDV: " + rdvs);

        // METTRE À JOUR LE PREMIER RDV ---
        if (!rdvs.isEmpty()) {
            RendezVousDTO toUpdate = rdvs.get(0);
            toUpdate.setMotif("MotifUpdated");
            boolean updated = service.updateRdv(toUpdate);
            System.out.println("Updated RDV1: " + updated);
            System.out.println("Rdv1 after update: " + service.getRdvById(toUpdate.getIdRDV()));
        }

        // ANNULER LE DEUXIÈME RDV ---
        if (rdvs.size() > 1) {
            Long idRdv2 = rdvs.get(1).getIdRDV();
            boolean canceled = service.cancelRdv(idRdv2);
            System.out.println("Canceled RDV2: " + canceled);
        }

        //  AJOUTER UN RDV SUR UN JOUR NON DISPONIBLE ---
        // Simuler un jour bloqué via AgendaMensuelService
        RendezVousDTO rdvBlocked = new RendezVousDTO(
                null,
                LocalDate.of(2025, 01, 01), 
                LocalTime.of(9, 0),
                "MotifBloque",
                "NoteBloque",
                "Prévu",
                1L,
                1L
        );
        System.out.println("Add RDV blocked day: " + service.addRdv(rdvBlocked));
    }
}

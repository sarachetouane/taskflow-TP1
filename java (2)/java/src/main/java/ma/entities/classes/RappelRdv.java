package ma.entities.classes;

import ma.mvc.controllers.RendezvousController;
import ma.mvc.dto.RendezVousDTO;

import javax.swing.*;
import java.time.LocalDate;
import java.util.List;

public class RappelRdv {

    private final RendezvousController controller;

    public RappelRdv(RendezvousController controller) {
        this.controller = controller;
        startRappel();
    }

    private void startRappel() {
        // Vérifie toutes les 5 minutes (300 000 ms)
        Timer timer = new Timer(300_000, e -> checkRdv());
        timer.setInitialDelay(0); // démarrer immédiatement
        timer.start();
    }

    private void checkRdv() {
        LocalDate today = LocalDate.now();
        LocalDate tomorrow = today.plusDays(1);

        // Récupère tous les RDV du jour et de demain
        List<RendezVousDTO> rdvs = controller.getAllRdv();
        for (RendezVousDTO r : rdvs) {
            if (r.getDateRdv().equals(today) || r.getDateRdv().equals(tomorrow)) {
                String msg = "Rendez-vous à venir:\n" +
                        "Date: " + r.getDateRdv() + "\n" +
                        "Heure: " + r.getHeure() + "\n" +
                        "Motif: " + r.getMotif() + "\n" +
                        "Patient ID: " + r.getIdPatient();
                // Affiche un pop-up
                JOptionPane.showMessageDialog(null, msg, "🔔 Rappel RDV", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }
}

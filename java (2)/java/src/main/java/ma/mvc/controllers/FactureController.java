package ma.mvc.controllers;

import ma.mvc.dto.FactureDTO;
import ma.service.FactureService;

import java.time.LocalDateTime;
import java.util.List;

public class FactureController {

    private FactureService service;

    public FactureController() {
        this.service = new FactureService();
    }

    public FactureDTO ajouterFacture(FactureDTO dto) {
        try {
            return service.ajouter(dto);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public FactureDTO payerFacture(long id, double montant) {
        try {
            return service.payerFacture(id, montant);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public FactureDTO consulterFacture(long id) {
        try {
            return service.consulter(id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<FactureDTO> consulterToutes() {
        try {
            return service.consulterTous();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    public void supprimerFacture(long id) {
        try {
            service.supprimer(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    // --- Ajouter une facture avec remise automatique si totale > 1000 ---
    public FactureDTO ajouterFactureAvecRemise(FactureDTO dto) {
        try {
            if (dto.getTotaleFacture() != null && dto.getTotaleFacture() > 1000) {
                double remise = dto.getTotaleFacture() * 0.05; // 5% remise
                dto.setTotaleFacture(dto.getTotaleFacture() - remise);
            }
            return service.ajouter(dto);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // --- Vérifier les factures impayées depuis plus de 30 jours ---
    public void notifierFacturesImpayees() {
        try {
            List<FactureDTO> factures = service.consulterTous();
            LocalDateTime now = LocalDateTime.now();
            for (FactureDTO f : factures) {
                if (f.getReste() != null && f.getReste() > 0 &&
                        f.getDateFacture() != null &&
                        java.time.temporal.ChronoUnit.DAYS.between(f.getDateFacture(), now) > 30) {

                    // Ici tu peux faire un message console, pop-up ou notifier par email
                    System.out.println("⚠ Facture ID " + f.getIdFacture() + " impayée depuis plus de 30 jours !");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public FactureDTO modifierFacture(FactureDTO dto) {
        try {
            return service.modifier(dto.getIdFacture(), dto);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

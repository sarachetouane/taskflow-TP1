package ma.dentalTech.mvc.controllers;

import ma.dentalTech.entities.dossierMedical.Consultation;
import ma.dentalTech.service.modules.dossierMedicale.api.ConsultationService;
import ma.dentalTech.service.modules.dossierMedicale.impl.ConsultationServiceImpl;

import java.time.LocalDate;
import java.util.List;

public class ConsultationController {

    private final ConsultationService consultationService = new ConsultationServiceImpl();

    public List<Consultation> getAllConsultations() {
        return consultationService.getAllConsultations();
    }

    public Consultation getConsultationById(Long id) {
        return consultationService.getConsultationById(id);
    }

    public void ajouterConsultation(Consultation consultation) {
        consultationService.createConsultation(consultation);
    }

    public void modifierConsultation(Consultation consultation) {
        consultationService.updateConsultation(consultation);
    }

    public void supprimerConsultation(Long id) {
        consultationService.deleteConsultation(id);
    }

    public List<Consultation> getByDossierMedical(Long dossierMedicalId) {
        return consultationService.getConsultationsByDossierMedical(dossierMedicalId);
    }

    public List<Consultation> getByDate(LocalDate date) {
        return consultationService.getConsultationsByDate(date);
    }

    public List<Consultation> getByStatut(String statut) {
        return consultationService.getConsultationsByStatut(statut);
    }
}

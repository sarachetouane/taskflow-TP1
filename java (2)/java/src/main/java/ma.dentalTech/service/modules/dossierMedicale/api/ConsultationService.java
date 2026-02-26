package ma.dentalTech.service.modules.dossierMedicale.api;


import ma.dentalTech.entities.dossierMedical.Consultation;
import java.time.LocalDate;
import java.util.List;

public interface ConsultationService {
    List<Consultation> getAllConsultations();
    Consultation getConsultationById(Long id);
    void createConsultation(Consultation consultation);
    void updateConsultation(Consultation consultation);
    void deleteConsultation(Long id);
    List<Consultation> getConsultationsByDossierMedical(Long dossierMedicalId);
    List<Consultation> getConsultationsByDate(LocalDate date);
    List<Consultation> getConsultationsByStatut(String statut);
}
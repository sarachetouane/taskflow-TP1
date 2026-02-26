package ma.dentalTech.service.modules.dossierMedicale.impl;

import ma.dentalTech.entities.dossierMedical.Consultation;
import ma.dentalTech.repository.modules.dossierMedical.api.ConsultationRepo;
import ma.dentalTech.repository.modules.dossierMedical.impl.ConsultationRepositoryImpl;
import ma.dentalTech.service.modules.dossierMedicale.api.ConsultationService;
import java.time.LocalDate;
import java.util.List;

public class ConsultationServiceImpl implements ConsultationService {
    private final ConsultationRepo consultationRepository = new ConsultationRepositoryImpl();

    @Override
    public List<Consultation> getAllConsultations() {
        return consultationRepository.findAll();
    }

    @Override
    public Consultation getConsultationById(Long id) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        Consultation consultation = consultationRepository.findById(id);
        if (consultation == null) throw new RuntimeException("Consultation non trouvée avec l'ID: " + id);
        return consultation;
    }

    @Override
    public void createConsultation(Consultation consultation) {
        if (consultation == null) throw new IllegalArgumentException("La consultation ne peut pas être null");
        validateConsultation(consultation);
        consultationRepository.create(consultation);
    }

    @Override
    public void updateConsultation(Consultation consultation) {
        if (consultation == null || consultation.getId() == null)
            throw new IllegalArgumentException("La consultation et son ID ne peuvent pas être null");
        validateConsultation(consultation);
        consultationRepository.update(consultation);
    }

    @Override
    public void deleteConsultation(Long id) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        consultationRepository.deleteById(id);
    }

    @Override
    public List<Consultation> getConsultationsByDossierMedical(Long dossierMedicalId) {
        if (dossierMedicalId == null) throw new IllegalArgumentException("L'ID du dossier médical ne peut pas être null");
        return consultationRepository.findByDossierMedicalId(dossierMedicalId);
    }

    @Override
    public List<Consultation> getConsultationsByDate(LocalDate date) {
        if (date == null) throw new IllegalArgumentException("La date ne peut pas être null");
        return consultationRepository.findByDate(date);
    }

    @Override
    public List<Consultation> getConsultationsByStatut(String statut) {
        if (statut == null || statut.trim().isEmpty())
            throw new IllegalArgumentException("Le statut ne peut pas être vide");
        return consultationRepository.findByStatut(statut);
    }

    private void validateConsultation(Consultation consultation) {
        if (consultation.getDate() == null)
            throw new IllegalArgumentException("La date de consultation est requise");
        if (consultation.getStatut() == null || consultation.getStatut().trim().isEmpty())
            throw new IllegalArgumentException("Le statut est requis");
        if (consultation.getDossierMedicalId() == null)
            throw new IllegalArgumentException("L'ID du dossier médical est requis");
    }
}
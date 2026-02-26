package ma.dentalTech.mvc.controllers;

import ma.dentalTech.entities.dossierMedical.Certificat;
import ma.dentalTech.service.modules.dossierMedicale.api.CertificatService;
import ma.dentalTech.service.modules.dossierMedicale.impl.CertificatServiceImpl;

import java.time.LocalDate;
import java.util.List;

public class CertificatController {

    private final CertificatService certificatService;

    public CertificatController() {
        this.certificatService = new CertificatServiceImpl();
    }

    public List<Certificat> getAllCertificats() {
        return certificatService.getAllCertificats();
    }

    public void ajouterCertificat(
            LocalDate dateDebut,
            LocalDate dateFin,
            Integer duree,
            String noteMedecin,
            Long dossierMedicalId,
            Long consultationId,
            String description
    ) {
        Certificat certificat = new Certificat();
        certificat.setDateDebut(dateDebut);
        certificat.setDateFin(dateFin);
        certificat.setDuree(duree);
        certificat.setNoteMedecin(noteMedecin);
        certificat.setDossierMedicalId(dossierMedicalId);
        certificat.setConsultationId(consultationId);
        certificat.setDescription(description);

        certificatService.createCertificat(certificat);
    }

    public void modifierCertificat(
            Long id,
            LocalDate dateDebut,
            LocalDate dateFin,
            Integer duree,
            String noteMedecin,
            Long dossierMedicalId,
            Long consultationId,
            String description
    ) {
        Certificat certificat = certificatService.getCertificatById(id);
        certificat.setDateDebut(dateDebut);
        certificat.setDateFin(dateFin);
        certificat.setDuree(duree);
        certificat.setNoteMedecin(noteMedecin);
        certificat.setDossierMedicalId(dossierMedicalId);
        certificat.setConsultationId(consultationId);
        certificat.setDescription(description);

        certificatService.updateCertificat(certificat);
    }

    public void supprimerCertificat(Long id) {
        certificatService.deleteCertificat(id);
    }
}

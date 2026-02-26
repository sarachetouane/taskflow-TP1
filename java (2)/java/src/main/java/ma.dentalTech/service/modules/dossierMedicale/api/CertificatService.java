package ma.dentalTech.service.modules.dossierMedicale.api;


import ma.dentalTech.entities.dossierMedical.Certificat;
import java.util.List;

public interface CertificatService {
    List<Certificat> getAllCertificats();
    Certificat getCertificatById(Long id);
    void createCertificat(Certificat certificat);
    void updateCertificat(Certificat certificat);
    void deleteCertificat(Long id);
    List<Certificat> getCertificatsByDossierMedical(Long dossierMedicalId);
    List<Certificat> getCertificatsByConsultation(Long consultationId);
}
package ma.dentalTech.service.modules.dossierMedicale.impl;

import ma.dentalTech.entities.dossierMedical.Certificat;
import ma.dentalTech.repository.modules.dossierMedical.api.CertificatRepo;
import ma.dentalTech.repository.modules.dossierMedical.impl.CertificatRepoImpl;
import ma.dentalTech.service.modules.dossierMedicale.api.CertificatService;
import java.util.List;

public class CertificatServiceImpl implements CertificatService {
    private final CertificatRepo certificatRepository = new CertificatRepoImpl();

    @Override
    public List<Certificat> getAllCertificats() {
        return certificatRepository.findAll();
    }

    @Override
    public Certificat getCertificatById(Long id) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        Certificat certificat = certificatRepository.findById(id);
        if (certificat == null) throw new RuntimeException("Certificat non trouvé avec l'ID: " + id);
        return certificat;
    }

    @Override
    public void createCertificat(Certificat certificat) {
        if (certificat == null) throw new IllegalArgumentException("Le certificat ne peut pas être null");
        validateCertificat(certificat);
        certificatRepository.create(certificat);
    }

    @Override
    public void updateCertificat(Certificat certificat) {
        if (certificat == null || certificat.getId() == null)
            throw new IllegalArgumentException("Le certificat et son ID ne peuvent pas être null");
        validateCertificat(certificat);
        certificatRepository.update(certificat);
    }

    @Override
    public void deleteCertificat(Long id) {
        if (id == null) throw new IllegalArgumentException("L'ID ne peut pas être null");
        certificatRepository.deleteById(id);
    }

    @Override
    public List<Certificat> getCertificatsByDossierMedical(Long dossierMedicalId) {
        if (dossierMedicalId == null) throw new IllegalArgumentException("L'ID du dossier médical ne peut pas être null");
        return certificatRepository.findByDossierMedicalId(dossierMedicalId);
    }

    @Override
    public List<Certificat> getCertificatsByConsultation(Long consultationId) {
        if (consultationId == null) throw new IllegalArgumentException("L'ID de la consultation ne peut pas être null");
        return certificatRepository.findByConsultationId(consultationId);
    }

    private void validateCertificat(Certificat certificat) {
        if (certificat.getDateDebut() == null)
            throw new IllegalArgumentException("La date de début est requise");
        if (certificat.getDateFin() == null)
            throw new IllegalArgumentException("La date de fin est requise");
        if (certificat.getDateFin().isBefore(certificat.getDateDebut()))
            throw new IllegalArgumentException("La date de fin doit être après la date de début");
        if (certificat.getDossierMedicalId() == null)
            throw new IllegalArgumentException("L'ID du dossier médical est requis");
    }
}
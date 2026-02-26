package ma.dentalTech.repository.modules.dossierMedical.api;




import ma.dentalTech.entities.dossierMedical.Certificat;
import ma.dentalTech.repository.common.CrudRepository;

import java.util.List;

public interface CertificatRepo extends CrudRepository<Certificat, Long> {
    List<Certificat> findByDossierMedicalId(Long dossierMedicalId);
    List<Certificat> findByConsultationId(Long consultationId);
}


package ma.dentalTech.service.modules.patient.api;

import ma.dentalTech.entities.patient.Patient;
import java.util.List;

public interface PatientService {
    void addPatient(Patient patient);
    void updatePatient(Patient patient);
    void deletePatient(Patient patient);
    void deletePatientById(Long id);
    Patient getPatientById(Long id);
    List<Patient> getAllPatients();
}


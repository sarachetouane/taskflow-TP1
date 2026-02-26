package ma.dentalTech.service.modules.patient.impl;
import ma.dentalTech.entities.patient.Patient;
import ma.dentalTech.repository.modules.patient.impl.PatientRepositoryImpl;
import ma.dentalTech.service.modules.patient.api.PatientService;
import java.util.List;

public class PatientServiceImpl implements PatientService {

    private PatientRepositoryImpl patientRepo = new PatientRepositoryImpl();

    @Override
    public void addPatient(Patient patient) {
        patientRepo.create(patient);
    }

    @Override
    public void updatePatient(Patient patient) {
        patientRepo.update(patient);
    }

    @Override
    public void deletePatient(Patient patient) {
        patientRepo.delete(patient);
    }

    @Override
    public void deletePatientById(Long id) {
        patientRepo.deleteById(id);
    }

    @Override
    public Patient getPatientById(Long id) {
        return patientRepo.findById(id);
    }

    @Override
    public List<Patient> getAllPatients() {
        return patientRepo.findAll();
    }
}

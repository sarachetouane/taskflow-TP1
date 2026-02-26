package ma.service;

import ma.entities.classes.Patient;
import ma.repository.PatientRepositoryImpl;

import java.sql.SQLException;
import java.util.List;

public class PatientService {

    private final PatientRepositoryImpl repo = new PatientRepositoryImpl();

    public PatientService() throws SQLException {
    }

    public void addPatient(Patient p) {
        repo.save(p);
    }

    public void updatePatient(Patient p) {
        repo.update(p);
    }

    public void deletePatient(long id) {
        repo.delete(id);
    }

    public List<Patient> getAllPatients() {
        return repo.findAll();
    }

    public Patient getPatientById(long id) {
        return repo.findById(id);
    }


}

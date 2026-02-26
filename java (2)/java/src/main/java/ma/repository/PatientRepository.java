package ma.repository;

import ma.entities.classes.Patient;
import java.util.List;

public interface PatientRepository {
    List<Patient> findAll();
    void save(Patient p);
    void update(Patient p);
    void delete(Long id);
     Patient findById(Long id);
}

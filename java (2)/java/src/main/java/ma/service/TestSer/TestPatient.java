package ma.service.TestSer;

import ma.entities.classes.Patient;
import ma.entities.enums.Assurance;
import ma.entities.enums.Sexe;
import ma.service.PatientService;

import java.time.LocalDate;
import java.util.List;

public class TestPatient {
    public static void main(String[] args) throws Exception {
        PatientService patientService = new PatientService();

        // Ajouter
        Patient p = new Patient();
        p.setNom("PatientTest");
        p.setDateDeNaissance(LocalDate.of(2000, 1, 1));
        p.setSexe(Sexe.Femme);
        p.setAdresse("AdresseTest");
        p.setTelephone("0600000000");
        p.setAssurance(Assurance.CNOPS);
        patientService.addPatient(p);

        // Lister
        List<Patient> patients = patientService.getAllPatients();
        System.out.println("All Patients: " + patients);

        // Modifier
        p.setIdPatient(patients.get(0).getIdPatient());
        p.setNom("PatientUpdated");
        patientService.updatePatient(p);

        // Supprimer
        patientService.deletePatient(p.getIdPatient());
        System.out.println("Deleted Patient");
    }
}

package ma.dentalTech.mvc.controllers;

import ma.dentalTech.entities.patient.Patient;
import ma.dentalTech.service.modules.patient.api.PatientService;
import ma.dentalTech.service.modules.patient.impl.PatientServiceImpl;

import java.util.List;

public class PatientController {

    private final PatientService patientService = new PatientServiceImpl();

    public void ajouterPatient(Patient patient) {
        patientService.addPatient(patient);
    }

    public void modifierPatient(Patient patient) {
        patientService.updatePatient(patient);
    }

    public void supprimerPatient(Patient patient) {
        patientService.deletePatient(patient);
    }

    public void supprimerPatientById(Long id) {
        patientService.deletePatientById(id);
    }

    public Patient getPatientById(Long id) {
        return patientService.getPatientById(id);
    }

    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }
}

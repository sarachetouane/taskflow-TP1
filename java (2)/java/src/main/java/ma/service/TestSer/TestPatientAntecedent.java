package ma.service.TestSer;

import ma.entities.classes.Antecedent;
import ma.entities.classes.Patient;
import ma.entities.enums.NiveauDeRisque;
import ma.service.AntecedentService;
import ma.service.PatientAntecedentService;
import ma.service.PatientService;

import java.util.List;

public class TestPatientAntecedent {
    public static void main(String[] args) throws Exception {
        PatientService patientService = new PatientService();
        AntecedentService antecedentService = new AntecedentService();
        PatientAntecedentService paService = new PatientAntecedentService();

        // Créer patient et antécédent
        Patient p = new Patient(); p.setNom("Patient1");
        patientService.addPatient(p);
        Long patientId = patientService.getAllPatients().get(0).getIdPatient();

        Antecedent a = new Antecedent(null, "Ant1", "Cat", NiveauDeRisque.MOYEN);
        antecedentService.addAntecedent(a);
        Long antId = antecedentService.getAllAntecedents().get(0).getId_Antecedent();

        // Lier
        paService.linkAntecedent(patientId, antId);
        System.out.println("Patient antecedents: " + paService.getAntecedentsByPatient(patientId));

        // Délier
        paService.unlinkAntecedent(patientId, antId);
        System.out.println("Patient antecedents après unlink: " + paService.getAntecedentsByPatient(patientId));
    }
}

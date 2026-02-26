package ma.repository.Testrep;

import ma.entities.classes.*;
import ma.entities.enums.*;
import ma.repository.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class TestRepositories {
    public static void main(String[] args) throws Exception {

        // --- AGENDA ---
        AgendaMensuelRepository agendaRepo = new AgendaMensuelRepository();
        AgendaMensuel agenda = new AgendaMensuel(Mois.JANVIER, List.of(1,2,3));
        System.out.println("Save Agenda: " + agendaRepo.save(agenda));
        System.out.println("All Agenda: " + agendaRepo.findAll());
        agenda.setJoursNonDisponible(List.of(1,2,3,4));
        System.out.println("Update Agenda: " + agendaRepo.update(agenda));
        System.out.println("Jours non dispo: " + agendaRepo.getJoursNonDisponibles(1, "JANVIER"));
        System.out.println("Delete Agenda: " + agendaRepo.deleteEnum("JANVIER"));

        // --- ANTECEDENT ---
        AntecedentRepository antecedentRepo = new AntecedentRepository();
        Antecedent a = new Antecedent(null, "TestAnt", "Cat", NiveauDeRisque.MOYEN);
        System.out.println("Save Antecedent: " + antecedentRepo.save(a));
        List<Antecedent> ants = antecedentRepo.findAll();
        Long antId = ants.get(ants.size()-1).getId_Antecedent();
        a.setId_Antecedent(antId);
        a.setNom("UpdatedAnt");
        System.out.println("Update Antecedent: " + antecedentRepo.update(a));
        System.out.println("Delete Antecedent: " + antecedentRepo.delete(antId));

        // --- PATIENT ---
        PatientRepositoryImpl patientRepo = new PatientRepositoryImpl();
        Patient p = new Patient();
        p.setNom("PatientTest");
        p.setDateDeNaissance(LocalDate.of(2000,1,1));
        p.setSexe(Sexe.Femme);
        p.setAdresse("AdresseTest");
        p.setTelephone("0600000000");
        p.setAssurance(Assurance.CNOPS);
        patientRepo.save(p);
        List<Patient> patients = patientRepo.findAll();
        Long patientId = patients.get(patients.size()-1).getIdPatient();
        System.out.println("All Patients: " + patients);
        p.setIdPatient(patientId);
        p.setNom("PatientUpdated");
        patientRepo.update(p);
        System.out.println("FindById: " + patientRepo.findById(patientId));
        patientRepo.delete(patientId);

        // --- PATIENT_ANTECEDENT ---
        PatientAntecedentRepository paRepo = new PatientAntecedentRepository();
        // Ajouter temporairement pour test
        patientRepo.save(p); patientId = patientRepo.findAll().get(patientRepo.findAll().size()-1).getIdPatient();
        antecedentRepo.save(a); antId = antecedentRepo.findAll().get(antecedentRepo.findAll().size()-1).getId_Antecedent();
        paRepo.add(patientId, antId);
        System.out.println("Patient Antecedents: " + paRepo.findByPatientId(patientId));
        paRepo.delete(patientId, antId);

        // --- FACTURE ---
        FactureRepository factureRepo = new FactureRepository();
        Facture f = new Facture((Long) null, 100.0, 50.0, 50.0, "NON_PAYE", LocalDateTime.now(), 1L);
        factureRepo.save(f);
        System.out.println("Facture saved with ID: " + f.getIdFacture());
        f.setTotaleFacture(100.0);
        factureRepo.save(f);
        System.out.println("Facture updated: " + factureRepo.findById(f.getIdFacture()));
        factureRepo.deleteById(f.getIdFacture());

        // --- RDV ---
        RendezvousRepositoryImpl rdvRepo = new RendezvousRepositoryImpl();
        Medecin m = new Medecin(); m.setIdMedecin(1L); // utiliser un medecin existant dans la DB
        Patient pa = patientRepo.findById(3L); // récupérer le patient existant depuis la DB

        RDV rdv = new RDV(LocalDate.now(), LocalTime.of(10,0), "Motif", "Note", "Prévu", m, pa);
        System.out.println("Add RDV: " + rdvRepo.add(rdv));
        List<RDV> rdvs = rdvRepo.findAll();
        Long rdvId = rdvs.get(rdvs.size()-1).getIdRDV();
        RDV rdvFromDb = rdvRepo.findById(1L);

        rdvFromDb.setMotif("700");
        System.out.println("Update RDV: " + rdvRepo.update(rdvFromDb));
        System.out.println("FindById RDV: " + rdvRepo.findById(rdvId));
        System.out.println("Delete RDV: " + rdvRepo.delete(rdvId));
    }
}

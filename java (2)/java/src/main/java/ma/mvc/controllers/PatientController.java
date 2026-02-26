package ma.mvc.controllers;

import ma.entities.classes.Patient;
import ma.entities.enums.Assurance;
import ma.entities.enums.Sexe;
import ma.mvc.ui.PatientPanel;
import ma.service.PatientService;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.time.LocalDate;
import java.util.List;

public class PatientController {
   // private final PatientUI view;
    private final PatientService service;
    private final PatientPanel view;

    public PatientController(PatientPanel view, PatientService service) {
        this.view = view;
        this.service = service;
        initController();
    }

    private void initController() {
        view.btnAdd.addActionListener(e -> ajouterPatient());
        view.btnUpdate.addActionListener(e -> modifierPatient());
        view.btnDelete.addActionListener(e -> supprimerPatient());
        view.btnRefresh.addActionListener(e -> refreshTable());

        // ===== Recherche par ID =====
        view.btnSearch.addActionListener(e -> rechercherParId());

        // ===== Sélection d'une ligne pour remplir le formulaire =====
        view.table.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if (!e.getValueIsAdjusting()) {
                    remplirFormulaireDepuisTable();
                }
            }
        });

        refreshTable();
    }

    private void ajouterPatient() {
        try {
            Patient p = new Patient(
                    null,
                    view.txtNom.getText(),
                    LocalDate.parse(view.txtDateNaissance.getText()),
                    (Sexe) view.comboSexe.getSelectedItem(),
                    view.txtAdresse.getText(),
                    view.txtTel.getText(),
                    (Assurance)      view.comboAssurance.getSelectedItem()
            );
            service.addPatient(p);
            refreshTable();
            JOptionPane.showMessageDialog(view, "✅ Patient ajouté avec succès !");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "⚠ Erreur lors de l’ajout : " + ex.getMessage());
        }
    }

    private void modifierPatient() {
        int row = view.table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "⚠ Sélectionnez un patient à modifier !");
            return;
        }
        try {
            Long id = ((Number) view.model.getValueAt(row, 0)).longValue();
            Patient p = new Patient(
                    id,
                    view.txtNom.getText(),
                    LocalDate.parse(view.txtDateNaissance.getText()),
                    (Sexe) view.comboSexe.getSelectedItem(),
                    view.txtAdresse.getText(),
                    view.txtTel.getText(),
                    (Assurance) view.comboAssurance.getSelectedItem()

            );
            service.updatePatient(p);
            refreshTable();
            JOptionPane.showMessageDialog(view, "✅ Patient modifié avec succès !");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "⚠ Erreur lors de la modification : " + ex.getMessage());
        }
    }

    private void supprimerPatient() {
        int row = view.table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "⚠ Sélectionnez un patient à supprimer !");
            return;
        }
        try {
            long id = ((Number) view.model.getValueAt(row, 0)).longValue();
            service.deletePatient(id);
            refreshTable();
            JOptionPane.showMessageDialog(view, "🗑 Patient supprimé !");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "⚠ Erreur lors de la suppression : " + ex.getMessage());
        }
    }

    public void refreshTable() {
        view.model.setRowCount(0);
        List<Patient> patients = service.getAllPatients();
        for (Patient p : patients) {
            view.model.addRow(new Object[]{
                    p.getIdPatient(),
                    p.getNom(),
                    p.getDateDeNaissance(),
                    p.getSexe(),
                    p.getAdresse(),
                    p.getTelephone(),
                    p.getAssurance()
            });
        }
    }

    private void rechercherParId() {
        try {
            String txt = view.txtSearchId.getText().trim();
            if (txt.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Veuillez saisir un ID", "Attention", JOptionPane.WARNING_MESSAGE);
                return;
            }

            long id = Long.parseLong(txt);
            Patient p = service.getPatientById(id);

            view.model.setRowCount(0); // vide table

            if (p != null) {
                view.model.addRow(new Object[]{
                        p.getIdPatient(),
                        p.getNom(),
                        p.getDateDeNaissance(),
                        p.getSexe(),
                        p.getAdresse(),
                        p.getTelephone(),
                        p.getAssurance()
                });
                remplirFormulaire(p);
            } else {
                JOptionPane.showMessageDialog(view, "Patient introuvable", "Info", JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "ID invalide", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void remplirFormulaireDepuisTable() {
        int row = view.table.getSelectedRow();
        if (row != -1) {
            view.txtNom.setText(view.model.getValueAt(row, 1).toString());
            view.txtDateNaissance.setText(view.model.getValueAt(row, 2).toString());
            view.comboSexe.setSelectedItem(view.model.getValueAt(row, 3));
            view.txtAdresse.setText(view.model.getValueAt(row, 4).toString());
            view.txtTel.setText(view.model.getValueAt(row, 5).toString());
            view.comboAssurance.setSelectedItem(view.model.getValueAt(row, 6));
        }
    }

    private void remplirFormulaire(Patient p) {
        view.txtNom.setText(p.getNom());
        view.txtDateNaissance.setText(p.getDateDeNaissance().toString());
        view.comboSexe.setSelectedItem(p.getSexe());
        view.txtAdresse.setText(p.getAdresse());
        view.txtTel.setText(p.getTelephone());
        view.comboAssurance.setSelectedItem(p.getAssurance());
    }
}

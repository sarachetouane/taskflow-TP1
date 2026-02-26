package ma.dentalTech.mvc.ui.medecin;

import ma.dentalTech.mvc.ui.panel.*;

import javax.swing.*;

import java.awt.*;


public class MedecinFrame extends JFrame {

    private JPanel contentPanel;

    public MedecinFrame() {
        setTitle("Espace Médecin");
        setSize(1200, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        add(createMenu(), BorderLayout.WEST);
        add(createContent(), BorderLayout.CENTER);
    }

    private JPanel createMenu() {
        JPanel menu = new JPanel();
        menu.setLayout(new GridLayout(8, 1, 5, 5));
        menu.setBackground(new Color(0, 150, 136));

        JButton btnPatients = new JButton("Patients");
        JButton btnConsult = new JButton("Consultations");
        JButton btnActes = new JButton("Actes");
        JButton btnOrdo = new JButton("Ordonnances");
        JButton btnPres = new JButton("Prescriptions");
        JButton btnCert = new JButton("Certificats");
        JButton btnInterv = new JButton("Interventions");
        JButton btndossiers = new JButton("Dossiers_medical");
        btnPatients.addActionListener(e -> showPanel("patients"));
        btnConsult.addActionListener(e -> showPanel("consult"));
        btnActes.addActionListener(e -> showPanel("actes"));
        btnOrdo.addActionListener(e -> showPanel("ordo"));
        btnPres.addActionListener(e -> showPanel("pres"));
        btnCert.addActionListener(e -> showPanel("cert"));
        btnInterv.addActionListener(e -> showPanel("Interv"));
        btndossiers.addActionListener(e -> showPanel("dossiers"));
        menu.add(btnPatients);
        menu.add(btnConsult);
        menu.add(btnActes);
        menu.add(btnOrdo);
        menu.add(btnPres);
        menu.add(btnCert);
        menu.add(btnInterv);
        menu.add(btndossiers);
        return menu;
    }

    private JPanel createContent() {
        contentPanel = new JPanel(new CardLayout());

        contentPanel.add(new PatientPanel(), "patients");
        contentPanel.add(new ConsultationPanel(), "consult");
        contentPanel.add(new ActePanel(), "actes");
        contentPanel.add(new OrdonnancePanel(), "ordo");
        contentPanel.add(new PrescriptionPanel(), "pres");
        contentPanel.add(new CertificatPanel(), "cert");
        contentPanel.add(new InterventionMedecinPanel(),"inter");
        contentPanel.add(new DossierMedicalPanel(),"dossiers");
        return contentPanel;
    }

    private void showPanel(String name) {
        CardLayout cl = (CardLayout) contentPanel.getLayout();
        cl.show(contentPanel, name);
    }
}

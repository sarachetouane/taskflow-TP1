USE rendmedical;

/* ===================== ADMIN ===================== */
INSERT INTO admin (idUser) VALUES
                               (15),(16),(17);

/* ===================== AGENDA MENSUEL ===================== */
INSERT INTO agendamensuel (id_medecin, mois, joursNonDisponible) VALUES
    (1, 'JANVIER', '1,2,3,4');

/* ===================== ANTECEDENT ===================== */
INSERT INTO antecedent (id_antecedent, nom, categorie, niveau_de_risque) VALUES
                                                                             (1, 'Diabètaaaaa', 'Maladie chronique', 'ELEVE'),
                                                                             (4, 'kd', 'kss', 'FAIBLE'),
                                                                             (6, '5', 'ki', 'MOYEN');

/* ===================== PATIENT ===================== */
INSERT INTO patient (id_patient, nom, date_naissance, sexe, adresse, telephone, assurance) VALUES
                                                                                               (12, 'ana Test', '1999-05-20', 'Femme', 'Rabat', '0612345678', 'CNSS'),
                                                                                               (22, 'hafsa', '2004-11-15', 'Homme', 'jks', '0715', 'CNOPS'),
                                                                                               (23, 'yassine', '2004-11-15', 'Homme', 'n58 sale', '0715383326', 'CNOPS');

/* ===================== DOSSIER MEDICAL ===================== */
INSERT INTO dossiermedical (idDM, dateCreation, idPatient) VALUES
                                                               (5, '2025-12-24', 22),
                                                               (6, '2026-01-03', 23);

/* ===================== CONSULTATION ===================== */
INSERT INTO consultation (idConsultation, dateConsultation, statut, observationMedecin, idDM) VALUES
                                                                                                  (1, '2025-11-15', 'PLANIFIE', 'null', 1),
                                                                                                  (3, '2026-01-03', 'PLANIFIE', 'null', 5);

/* ===================== CERTIFICAT ===================== */
INSERT INTO certificat (idCertif, dateDebut, dateFin, duree, noteMedecin, idDM, idConsultation) VALUES
                                                                                                    (18, '2025-01-01', '2025-01-02', 2, 'tres malade', 5, 1),
                                                                                                    (19, '2025-01-01', '2025-01-02', 3, 'a faire', 5, 1);

/* ===================== FACTURE ===================== */
INSERT INTO facture (idFacture, totaleFacture, totalePaye, reste, statut, dateFacture, idDM) VALUES
                                                                                                 (3, 1000, 1000, 0, 'PAYE', '2025-10-26 20:20:00', 3),
                                                                                                 (11, 1330, 0, 1330, 'NON_PAYE', '2025-10-26 20:29:00', 3),
                                                                                                 (12, 1000, 1000, 0, 'PAYE', '2025-10-26 20:20:00', 3),
                                                                                                 (13, 1000, 1000, 0, 'PAYE', '2025-10-26 20:20:00', 3),
                                                                                                 (15, 1000, 1000, 0, 'PAYE', '2025-11-27 09:09:00', 5);

/* ===================== MEDECIN ===================== */
INSERT INTO medecin (specialite, agenda_mensuel, idUser) VALUES
                                                             ('Dentise', NULL, 18),
                                                             ('dentiste', NULL, 19),
                                                             ('Dentisteee', NULL, 22);

/* ===================== ORDONNANCE ===================== */
INSERT INTO ordonnance (idOrd, dateOrd, idDM, idConsultation) VALUES
    (2, '2026-01-02', 5, 1);

/* ===================== PRESCRIPTION ===================== */
INSERT INTO prescription (idPrescription, quantite, frequence, dureeEnJours, idOrd, idMedicament) VALUES
    (2, 1000, '2', 30, 1, 1);

/* ===================== PATIENT_ANTECEDENT ===================== */
INSERT INTO patient_antecedent (idPatient, idAntecedent, dateAjout) VALUES
                                                                        (12, 1, '2025-12-26'),
                                                                        (12, 4, '2026-01-12'),
                                                                        (21, 1, '2026-01-12');

/* ===================== RDV ===================== */
INSERT INTO rdv (id_rdv, date_rdv, heure, motif, note_medecin, statut, id_patient, id_medecin) VALUES
                                                                                                   (1,'2026-01-08','09:00:00','Consultation générale','', 'Annulé',12,21),
                                                                                                   (2,'2026-01-11','09:00:00','Consultation générale','', 'Prévu',12,21),
                                                                                                   (3,'2026-01-11','09:00:00','Consultation générale','', 'Prévu',12,21),
                                                                                                   (4,'2026-01-12','09:00:00','Consultation générale','', 'Prévu',12,21),
                                                                                                   (5,'2026-01-12','09:00:00','Consultation générale','', 'Prévu',12,21),
                                                                                                   (6,'2026-01-04','09:00:00','Consultation générale','', 'Prévu',12,21),
                                                                                                   (7,'2026-01-01','09:00:00','Consultation générale','', 'Prévu',12,21),
                                                                                                   (8,'2025-01-01','09:00:00','Consultation générale','', 'Prévu',12,21),
                                                                                                   (9,'2025-01-01','09:00:00','Consultation générale','k','Prévu',12,21),
                                                                                                   (10,'2026-01-08','09:00:00','Consultation générale','', 'Annulé',12,21),
                                                                                                   (11,'2026-01-11','09:00:00','Consultation générale','', 'Prévu',12,21),
                                                                                                   (12,'2026-01-11','09:00:00','Consultation générale','', 'Prévu',12,21),
                                                                                                   (13,'2026-01-12','09:00:00','Consultation générale','', 'Prévu',12,21),
                                                                                                   (14,'2026-01-12','09:00:00','Consultation générale','', 'Prévu',12,21),
                                                                                                   (15,'2026-01-04','09:00:00','Consultation générale','', 'Prévu',12,21),
                                                                                                   (16,'2026-01-01','09:00:00','Consultation générale','', 'Prévu',12,21),
                                                                                                   (17,'2025-01-01','09:00:00','Consultation générale','', 'Prévu',12,21),
                                                                                                   (18,'2025-01-01','09:00:00','Consultation générale','k','Prévu',12,21),
                                                                                                   (19,'2025-01-03','09:00:00','Consultation générale','kp','Prévu',12,21),
                                                                                                   (20,'2026-02-06','10:00:00','consultation','ki','Prévu',12,21),
                                                                                                   (21,'2026-02-06','10:00:00','consultation','ki','Prévu',12,21),
                                                                                                   (22,'2026-01-03','10:00:00','consultation','ki','Annulé',12,21),
                                                                                                   (23,'2026-03-03','10:00:00','consultation','ki','Annulé',22,21);

/* ===================== ROLE ===================== */
INSERT INTO role (idRole, libelle) VALUES
                                       (1,'MEDECIN'),
                                       (2,'SECRETAIRE'),
                                       (3,'ADMIN');

/* ===================== ROLE_PRIVILEGES ===================== */
INSERT INTO role_privileges (idRole, privilege) VALUES
                                                    (3,'GERER_MEDECINS'),
                                                    (3,'GERER_PRIVILEGES'),
                                                    (1,'Créer ordonnance'),
                                                    (1,'Voir ses RDV'),
                                                    (2,'Voir factures'),
                                                    (3,'GERER_ADMINS'),
                                                    (2,'Créer RDV'),
                                                    (2,'GERER_PATIENT'),
                                                    (3,'GERER_SECRETAIRES');

/* ===================== SECRETAIRE ===================== */
INSERT INTO secretaire (idUser, numCnss, commission) VALUES
                                                         (23,'assm',100),
                                                         (21,'ADFRT',2000);

/* ===================== STAFF ===================== */
INSERT INTO staff (idUser, salaire, prime, dateRecrutement, soldeConge) VALUES
                                                                            (18,100000,12000,'2024-11-17',17000),
                                                                            (19,100000,100000,'2024-11-17',20000),
                                                                            (22,100000,7000,'2025-12-25',2000),
                                                                            (23,3500,2000,'2024-01-01',410);

/* ===================== UTILISATEUR ===================== */
INSERT INTO utilisateur (idUser, nom, email, adresse, cin, tel, sexe, login, motDePass, lastLoginDate, dateNaissance) VALUES
                                                                                                                          (4,'bakkali','bakkali@gmail.com','nr 20 hay riad rabat','GE1245','0615487900','Homme','bakkali@gmail.com','bakkali123','2025-12-11','1995-01-05'),
                                                                                                                          (5,'kadiri','kadiri@gmail.com','nr 17 appt 05 sale','GI789','0788140505','Femme','kadiri@gmail.com','kadiri123','2025-12-01','2000-07-15'),
                                                                                                                          (6,'mrabet','mrabet@gmail.com','nr 15 hay essalam temara','SE478','0678049923','Homme','mrabet@gmail.com','mrabet123','2025-12-13','1996-04-16'),
                                                                                                                          (17,'adminTest','admin@test.com','Rabat','AA111','06000000','Homme','admin','123456',NULL,'1990-01-01'),
                                                                                                                          (16,'test','test@gmail.com','test','AA111','0600000','Homme','test','12345678',NULL,'1990-01-01'),
                                                                                                                          (14,'ggggg','ggggg@','gggggggg','gggg','44444','Femme','gggggg','ggggghhhh','2024-12-12','2024-12-12'),
                                                                                                                          (18,'hafsa','hafsa@gmail.com','n 58 khenitre','AE313356','0715383326','Femme','hafsa@gmail.com','hafsa123',NULL,'2003-07-05'),
                                                                                                                          (19,'yassmine','yassmine@gmail.com','n20 lotissement said hajji','AS12304','07182205149','Femme','yassmine@gmail.com','yassmine123',NULL,'2003-07-05'),
                                                                                                                          (22,'M.ROUDANI','roudani@gmail.com','passage','ASIN20','007169854','Homme','roudani@gmail.com','roudani123',NULL,'1990-01-01'),
                                                                                                                          (23,'A.LAHLOU','lahlou@gmail.com','shooul','ASDRYG','0715639870','Femme','lahlou@gmail.com','lahlou123',NULL,'1990-01-01');

/* ===================== UTILISATEUR ROLE ===================== */
INSERT INTO utilisateurrole (idUser, idRole) VALUES
                                                 (4,1),(5,2),(6,3),(14,1),
                                                 (18,1),(19,1),(21,2),(22,1),(23,2);
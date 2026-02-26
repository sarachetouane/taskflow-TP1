/* ===================== CABINET MEDICAL ===================== */
CREATE TABLE cabinetmedical (
                               idCabinet BIGINT AUTO_INCREMENT PRIMARY KEY,
                               nom VARCHAR(100) NOT NULL,
                               adresse VARCHAR(255),
                               telephone VARCHAR(20),
                               email VARCHAR(150),
                               heureOuverture TIME,
                               heureFermeture TIME,
                               capacitePatients INT,
                               specialite VARCHAR(100),
                               actif BOOLEAN DEFAULT TRUE
) ENGINE=InnoDB;

/* ===================== CHARGE ===================== */
CREATE TABLE charge (
                        idCharge BIGINT AUTO_INCREMENT PRIMARY KEY,
                        libelle VARCHAR(100) NOT NULL,
                        description TEXT,
                        montant DECIMAL(15,2) NOT NULL,
                        dateCharge DATE NOT NULL,
                        typeCharge ENUM('SALAIRE','LOYER','MATERIEL','AUTRE') NOT NULL,
                        categorie ENUM('FIXE','VARIABLE') NOT NULL,
                        recurrent BOOLEAN DEFAULT FALSE,
                        frequenceMois INT,
                        idCabinet BIGINT,
                        FOREIGN KEY (idCabinet) REFERENCES cabinetmedical(idCabinet)
) ENGINE=InnoDB;

/* ===================== REVENUE ===================== */
CREATE TABLE revenue (
                         idRevenue BIGINT AUTO_INCREMENT PRIMARY KEY,
                         libelle VARCHAR(100) NOT NULL,
                         description TEXT,
                         montant DECIMAL(15,2) NOT NULL,
                         dateRevenue DATE NOT NULL,
                         typeRevenue ENUM('CONSULTATION','ACTE','PRODUIT','AUTRE') NOT NULL,
                         source ENUM('PATIENT','ASSURANCE','AUTRE') NOT NULL,
                         idPatient INT,
                         idFacture BIGINT,
                         idCabinet BIGINT,
                         paye BOOLEAN DEFAULT FALSE,
                         datePaiement DATE,
                         FOREIGN KEY (idPatient) REFERENCES patient(id_patient),
                         FOREIGN KEY (idFacture) REFERENCES facture(idFacture),
                         FOREIGN KEY (idCabinet) REFERENCES cabinetmedical(idCabinet)
) ENGINE=InnoDB;

/* ===================== STATISTIQUE ===================== */
CREATE TABLE statistique (
                             idStatistique BIGINT AUTO_INCREMENT PRIMARY KEY,
                             periodeDebut DATE NOT NULL,
                             periodeFin DATE NOT NULL,
                             totalRevenues DECIMAL(15,2) DEFAULT 0,
                             totalCharges DECIMAL(15,2) DEFAULT 0,
                             beneficeNet DECIMAL(15,2) DEFAULT 0,
                             nombrePatients INT DEFAULT 0,
                             nombreConsultations INT DEFAULT 0,
                             nombreActes INT DEFAULT 0,
                             revenuMoyenParPatient DECIMAL(15,2) DEFAULT 0,
                             idCabinet BIGINT,
                             typePeriode ENUM('JOUR','MOIS','ANNEE') NOT NULL,
                             FOREIGN KEY (idCabinet) REFERENCES cabinetmedical(idCabinet)
) ENGINE=InnoDB;

/* ===================== CABINET MEDICAL ===================== */
CREATE TABLE cabinetmedical (
                               idCabinet BIGINT AUTO_INCREMENT PRIMARY KEY,
                               nom VARCHAR(100) NOT NULL,
                               adresse VARCHAR(255),
                               telephone VARCHAR(20),
                               email VARCHAR(150),
                               heureOuverture TIME,
                               heureFermeture TIME,
                               capacitePatients INT,
                               specialite VARCHAR(100),
                               actif BOOLEAN DEFAULT TRUE
) ENGINE=InnoDB;

/* ===================== CHARGE ===================== */
CREATE TABLE charge (
                        idCharge BIGINT AUTO_INCREMENT PRIMARY KEY,
                        libelle VARCHAR(100) NOT NULL,
                        description TEXT,
                        montant DECIMAL(15,2) NOT NULL,
                        dateCharge DATE NOT NULL,
                        typeCharge ENUM('SALAIRE','LOYER','MATERIEL','AUTRE') NOT NULL,
                        categorie ENUM('FIXE','VARIABLE') NOT NULL,
                        recurrent BOOLEAN DEFAULT FALSE,
                        frequenceMois INT,
                        idCabinet BIGINT,
                        FOREIGN KEY (idCabinet) REFERENCES cabinetmedical(idCabinet)
) ENGINE=InnoDB;

/* ===================== REVENUE ===================== */
CREATE TABLE revenue (
                         idRevenue BIGINT AUTO_INCREMENT PRIMARY KEY,
                         libelle VARCHAR(100) NOT NULL,
                         description TEXT,
                         montant DECIMAL(15,2) NOT NULL,
                         dateRevenue DATE NOT NULL,
                         typeRevenue ENUM('CONSULTATION','ACTE','PRODUIT','AUTRE') NOT NULL,
                         source ENUM('PATIENT','ASSURANCE','AUTRE') NOT NULL,
                         idPatient INT,
                         idFacture BIGINT,
                         idCabinet BIGINT,
                         paye BOOLEAN DEFAULT FALSE,
                         datePaiement DATE,
                         FOREIGN KEY (idPatient) REFERENCES patient(id_patient),
                         FOREIGN KEY (idFacture) REFERENCES facture(idFacture),
                         FOREIGN KEY (idCabinet) REFERENCES cabinetmedical(idCabinet)
) ENGINE=InnoDB;

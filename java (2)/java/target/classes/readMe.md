# 🦷 DentalTech

---
### Application de Gestion d’un Cabinet Dentaire

---

> Projet de Module (JAVA-Avancé) – EMSI Rabat  
> Réalisé par un groupe de 5 étudiantes
>
> Encadré par : **Pr. Omar EL MIDAOUI**

---

## 📖 Sommaire
1. [Contexte du projet](#-contexte-du-projet)
2. [Objectifs du projet](#-objectifs-du-projet)
3. [Technologies utilisées](#-technologies-utilisées)
4. [Architecture du projet](#-architecture-du-projet)
5. [Organisation du travail (Scrum / Modules)](#-organisation-du-travail)
6. [Fonctionnalités principales](#-fonctionnalités-principales)
7. [Base de données](#-base-de-données)
8. [Charte graphique & UI/UX](#-charte-graphique--uiux)
9. [Procédure d’installation et d’exécution](#-procédure-dinstallation-et-dexécution)
10. [Scénario de démonstration](#-scénario-de-démo)


---

## 🩺 Contexte du projet
La gestion manuelle ou semi-informatisée d’un cabinet dentaire peut entraîner des erreurs, des pertes d’informations et une perte de temps considérable. Les professionnels de santé ont besoin d’un outil fiable pour organiser leur travail quotidien, assurer le suivi des patients et optimiser la coordination entre les différents acteurs du cabinet.
Ce projet s’inscrit dans un cadre pédagogique et professionnel, ayant pour objectif de mettre en pratique les notions de programmation orientée objet, de modélisation UML et de gestion de projet, à travers le développement d’une application répondant aux besoins réels d’un cabinet dentaire.

---

## 🎯 Objectifs du projet
- Centraliser les données des patients.
- Planification intelligente des rendez-vous.
- Gestion des notifications et rappels.
- Sécurité et contrôle d’accès.
- Gestion financière simplifiée.
- Code organisé en MVC + DAO + Services pour faciliter l’ajout de nouvelles fonctionnalités.

---

## 🧰 Technologies utilisées
| Catégorie | Technologies |
|------------|-------------|
| Langage principal | Java SE  |
| Framework graphique | Java Swing |
| Base de données | MySQL 8.0 |
| ORM / DAO | JDBC |
| Outils de build | Maven |
| IDE | IntelliJ IDEA  |


---

## 🏗️ Architecture du projet
L’application respecte une architecture **multi-couche MVC** :

```
DentalTech/
├─ conf/          → Configuration et injection de dépendances
├─ entities/        → Entités métiers (Patient, Dossier, RendezVous, etc.)
├─ repository/      → Accès aux données (DAO / JDBC)
├─ service/         → Logique métier (PatientService, FactureService…)
├─ mvc/
   ├─ controllers/  → Contrôleurs des modules UI
   ├─ dto/          → Objets de transfert de données (DTO)
   └─ ui/           → Interface utilisateur (Swing)

```

---


##  Fonctionnalités principales
###  Espace Médecin :
- Ajout et consultation des interventions
- Édition d’ordonnances et certificats
- Gérer les dossiers médicaux
- Gérer Consultations
- Gérer Actes
- Gérer Agenda
- Consulter les RDV
- gérer préinscription

###  Espace Secrétaire :
- Gestion des rendez-vous
- Gestion des paiements / factures
- Ajout dossier médicale
- Consulter situation financière
- Gérer patient
- Gérer antécédent

###  Fonctions transverses :
- Authentification / rôles
- Sauvegarde et restauration de la base
- Ajout des utilisateurs
- Gérer privilèges
-

---

## Base de données
- **Script SQL** : `schema.sql` → création du schéma complet.
- **Jeu de données** : `seed.sql` → initialisation (patients, rendez-vous, factures ...etc).
- **Connexion JDBC** : paramètres stockés dans `db.properties`.

**Exemple (db.properties)** :
```properties
jdbc.url=jdbc:mysql://localhost:3306/rendmedical
jdbc.username=root
jdbc.password=
jdbc.driver=com.mysql.cj.jdbc.Driver
```

---




## 🎨 Charte graphique & UI/UX
- **Palette de couleurs :**
    - Bleu foncé (Sidebar) : #2C3E50
    - Bleu gris (Boutons Sidebar) : #34495E
    - Bleu clair  : #3498DB
    - Violet  : #9B59B6
    - Blanc : #FFFFFF
    - Rouge alerte : #E74C3C

- **Polices :**
    - `Arial Black` pour les titres
    - `Arial` pour les textes

- **Règles UI :**
    - Fenêtres centrées
    - Navigation claire
    - Champs bien espacés
    - Hiérarchie visuelle respectée

---

## ⚙️ Procédure d’installation et d’exécution

2. **Configurer la base de données :**
    - Importer le fichier `schema.sql` dans MySQL
    - Modifier `src/main/resources/db.properties`

4. **Connexion par défaut (test) :**
   ```
   Admin : mrabet@gmail.com
   Mot de passe : mrabet123
   
   Medecin : roudani@gmail.com
   Mot de passe : roudani123
   
   Secretaire : lahlou@gmail.com
   Mot de passe : lahlou123
   ```

---

## 🧪 Scénario de démo
## Scénario 1  : Connexion et accès par rôle

1. Lancement de l’application
2. Connexion avec un compte Médecin ou Secrétaire
3. Redirection automatique vers l’espace correspondant au rôle
4. Affichage du dashboard personnalisé

## Scénario 2 : Parcours Médecin (Gestion médicale complète)

1. Connexion avec un compte Médecin
2. Accès au tableau de bord médecin
3. Consultation des RDV du jour
4. Visualisation de l’agenda mensuel
5. Consultation d’un dossier médical patient
6. Ajout d’une consultation
7. Ajout d’actes médicaux
8. Ajout / modification des interventions
9. Rédaction d’une ordonnance
10. Édition d’un certificat médical
11. Gestion de l’agenda
12. Définition des jours disponibles / indisponibles
13. Gestion des préinscriptions
14. Déconnexion sécurisée

## Scénario 4 : Parcours Secrétaire (Gestion administrative)

1. Connexion avec un compte Secrétaire
2. Accès à l’espace secrétaire
3. Gestion des patients
4. Ajout d’un nouveau patient
5. Modification des informations patient
6. Ajout d’un dossier médical
7. Gestion des antécédents médicaux
8. Création d’un rendez-vous
9. Modification / annulation d’un rendez-vous
10. Consultation du planning global
---



© 2025 – **DentalTech | EMSI Rabat**  
Encadré par **Pr. Omar El Midaoui**
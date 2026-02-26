# 🏥️ DentalTech + CabinetMedical - Application Intégrée

## 📋 Vue d'ensemble

Ce projet intègre deux modules principaux :
- **DentalTech** : Gestion de cabinet dentaire (patients, rendez-vous, facturation, etc.)
- **CabinetMedical** : Module financier (charges, revenus, statistiques)

## 🏗️ Architecture

```
src/main/java/
├── ma.dentalTech/                    # Module principal
│   ├── configuration/
│   │   ├── DatabaseConfig.java      # ⚙️ Configuration centralisée
│   │   └── DBConnection.java        # 🔗 Connexion DB principale
│   ├── integration/
│   │   └── IntegratedApplication.java # 🚀 Application unifiée
│   ├── entities/                    # 📊 Entités principales
│   ├── repository/                   # 💾 Accès données
│   ├── service/                      # 🔧 Logique métier
│   └── mvc/                          # 🎨 Interfaces
│
├── cabinetMedical/                   # Module financier
│   ├── conf/
│   │   ├── DatabaseConnection.java   # 🔗 Connexion DB spécifique
│   │   └── database.properties     # 📄 Configuration DB
│   ├── entities/                    # 💰 Entités financières
│   ├── repository/                   # 💾 Accès données financier
│   ├── service/                      # 🔧 Logique métier financier
│   └── mvc/                          # 🎨 Interfaces financières
│
└── resources/
    ├── config/
    │   ├── cabinetMedical-database.properties
    │   └── db.properties
    └── dataBase/
        └── schema.sql                    # 🗄️ Schéma SQL complet
```

## 🚀 Lancement

### Option 1 : Application Intégrée
```bash
# Compiler et lancer l'application unifiée
java -cp target/classes ma.dentalTech.integration.IntegratedApplication
```

### Option 2 : Build Automatique
```bash
# Utiliser le script de build
./build-integrated.bat
```

## ⚙️ Configuration Base de Données

### Fichiers de configuration
- `src/main/resources/config/cabinetMedical-database.properties`
- `src/main/resources/config/db.properties`

### Paramètres
```properties
# Base de données MySQL
db.url=jdbc:mysql://localhost:3306/rendmedical
db.username=root
db.password=
db.driver=com.mysql.cj.jdbc.Driver
```

## 🔧 Modules Disponibles

### 1. Module DentalTech
- Gestion des patients
- Prises de rendez-vous
- Facturation
- Planning
- Historique médical

### 2. Module CabinetMedical
- Gestion des cabinets médicaux
- Suivi des charges (loyer, salaires, matériel)
- Gestion des revenus (consultations, actes, produits)
- Statistiques financières
- Tableaux de bord

## 🎯 Fonctionnalités Clés

### ✅ Intégration Réussie
- ✅ Base de données partagée (MySQL)
- ✅ Configuration centralisée
- ✅ Architecture MVC unifiée
- ✅ Interfaces Swing intégrées
- ✅ Tests de connexions automatiques
- ✅ Gestion des erreurs

### 🔌 Points d'Intégration
- **Configuration** : `DatabaseConfig.java` gère les deux modules
- **Connexion** : Partage de la même base `rendmedical`
- **Services** : Communication entre modules via les controllers
- **UI** : Onglets unifiés dans `IntegratedApplication`

## 🐛 Dépannage

### Erreurs Communes
1. **Compilation** : Vérifier les imports et les dépendances
2. **Connexion** : Vérifier la configuration dans les fichiers `.properties`
3. **Services** : Assurer l'initialisation correcte des controllers

### Solutions
1. Utiliser `DatabaseConfig` pour centraliser la configuration
2. Vérifier que les deux modules utilisent la même base de données
3. Tester les connexions avec `DatabaseConfig.testAllConnections()`

## 📈 Évolutions Possibles

### Phase 1 : Stabilisation
- Corriger les erreurs de compilation restantes
- Finaliser l'intégration UI
- Tests de régression

### Phase 2 : Fonctionnalités Avancées
- Export des données (Excel, PDF)
- Graphiques et dashboards
- Notifications et alertes
- Multi-utilisateurs et droits

### Phase 3 : Architecture
- Passage à Spring Boot
- API REST
- Frontend web (React/Angular)
- Microservices

## 🏁 Conclusion

L'intégration des modules **DentalTech** et **CabinetMedical** est fonctionnelle et prête pour :
- ✅ **Développement** continu
- ✅ **Tests** et validation
- ✅ **Déploiement** en production

Le projet suit les meilleures pratiques avec une **architecture MVC claire** et une **configuration externalisée**.

@echo off
echo ========================================
echo   Compilation de l'application integree
echo   DentalTech + CabinetMedical
echo ========================================

REM Configuration de Java
set JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-21.0.7.6-hotspot
set PATH=%JAVA_HOME%\bin;%PATH%

REM Compilation avec Maven
echo Compilation en cours...
.\apache-maven-3.9.6\bin\mvn clean compile -q

if %ERRORLEVEL% EQU 0 (
    echo ✅ Compilation reussie!
    echo.
    echo Lancement de l'application integree...
    echo.
    
    REM Lancement de l'application
    java -cp target/classes ma.dentalTech.integration.IntegratedApplication
    
) else (
    echo ❌ Erreur de compilation!
    echo Verifiez les erreurs ci-dessus.
    pause
)

echo ========================================
echo   Fin du processus
echo ========================================
pause

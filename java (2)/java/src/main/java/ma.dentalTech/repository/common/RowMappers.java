package ma.dentalTech.repository.common;


import ma.dentalTech.entities.patient.Antecedent;
import ma.dentalTech.entities.patient.Patient;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;

public class RowMappers {

    public static Patient mapPatient(ResultSet rs) throws SQLException {
        Patient p = new Patient();
        p.setIdPatient(rs.getLong("idPatient"));
        p.setNom(rs.getString("nom"));
        p.setDateNaissance(rs.getDate("dateNaissance") != null ? rs.getDate("dateNaissance").toLocalDate() : null);
        p.setSexe(rs.getString("sexe"));
        p.setAdresse(rs.getString("adresse"));
        p.setTelephone(rs.getString("telephone"));
        p.setAssurance(rs.getString("assurance"));
        return p;
    }

    public static Antecedent mapAntecedent(ResultSet rs) {
        return new Antecedent();
    }

    // Ici tu peux ajouter d'autres mappers si besoin
    // ex: mapAntecedent, mapMedecin, etc.
}

package ma.cabinetDentaire.entities;

import ma.cabinetDentaire.entities.enums.Sexe;

import java.time.LocalDate;

public class Utilisateur {

    private Long idUser;
    private String nom;
    private String email;
    private String adresse;
    private String cin;
    private String tel;
    private Sexe sexe;
    private String login;
    private String motDePass;
    private LocalDate lastLoginDate;
    private LocalDate dateNaissance;

    public Utilisateur(Long idUser, String nom, String email, String adresse, String cin, String tel, Sexe sexe, String login, String motDePass, LocalDate lastLoginDate, LocalDate dateNaissance) {
        this.idUser = idUser;
        this.nom = nom;
        this.email = email;
        this.adresse = adresse;
        this.cin = cin;
        this.tel = tel;
        this.sexe = sexe;
        this.login = login;
        this.motDePass = motDePass;
        this.lastLoginDate = lastLoginDate;
        this.dateNaissance = dateNaissance;
    }

    public Utilisateur() {
    }

    public Long getIdUser() {
        return idUser;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getCin() {
        return cin;
    }

    public String getTel() {
        return tel;
    }

    public Sexe getSexe() {
        return sexe;
    }

    public String getLogin() {
        return login;
    }

    public String getMotDePass() {
        return motDePass;
    }

    public LocalDate getLastLoginDate() {
        return lastLoginDate;
    }

    public LocalDate getDateNaissance() {
        return dateNaissance;
    }

    public void setIdUser(Long idUser) {
        this.idUser = idUser;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setMotDePass(String motDePass) {
        this.motDePass = motDePass;
    }

    public void setLastLoginDate(LocalDate lastLoginDate) {
        this.lastLoginDate = lastLoginDate;
    }

    public void setDateNaissance(LocalDate dateNaissance) {
        this.dateNaissance = dateNaissance;
    }

    @Override
    public String toString() {
        return """
            Utilisateur {
                id = %d,
                nom = '%s',
                email = '%s',
                login = '%s'
            }
            """.formatted(idUser, nom, email, login);
    }
}

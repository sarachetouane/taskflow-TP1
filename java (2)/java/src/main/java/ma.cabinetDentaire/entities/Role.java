package ma.cabinetDentaire.entities;

import ma.cabinetDentaire.entities.enums.Libelle;

public class Role {

    private Long idRole;
    private Libelle libelle;

    public Role(Long idRole, Libelle libelle) {
        this.idRole = idRole;
        this.libelle = libelle;

    }

    public Role() {
    }

    // ================= GETTERS / SETTERS =================

    public Long getIdRole() {
        return idRole;
    }

    public void setIdRole(Long idRole) {
        this.idRole = idRole;
    }

    public Libelle getLibelle() {
        return libelle;
    }

    public void setLibelle(Libelle libelle) {
        this.libelle = libelle;
    }


    @Override
    public String toString() {
        return "Role{" +
                "idRole=" + idRole +
                ", libelle=" + libelle +
                '}';
    }
}

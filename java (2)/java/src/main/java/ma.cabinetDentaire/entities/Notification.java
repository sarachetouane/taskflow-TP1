package ma.cabinetDentaire.entities;

import ma.cabinetDentaire.entities.enums.TitreNotif;
import ma.cabinetDentaire.entities.enums.TypeNotif;
import ma.cabinetDentaire.entities.enums.PrioriteNotif;

import java.time.LocalDate;
import java.time.LocalTime;

public class Notification {

    private Long id;
    private TitreNotif titre;
    private String message;
    private LocalDate date;
    private LocalTime time;
    private TypeNotif type;
    private PrioriteNotif priorite;

    public Notification(Long id, TitreNotif titre, String message, LocalDate date, LocalTime time, TypeNotif type, PrioriteNotif priorite) {
        this.id = id;
        this.titre = titre;
        this.message = message;
        this.date = date;
        this.time = time;
        this.type = type;
        this.priorite = priorite;
    }

    public Notification(){

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TitreNotif getTitre() {
        return titre;
    }

    public void setTitre(TitreNotif titre) {
        this.titre = titre;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public TypeNotif getType() {
        return type;
    }

    public void setType(TypeNotif type) {
        this.type = type;
    }

    public PrioriteNotif getPriorite() {
        return priorite;
    }

    public void setPriorite(PrioriteNotif priorite) {
        this.priorite = priorite;
    }

    @Override
    public String toString() {
        return "Notification{" +
                "id=" + id +
                ", titre=" + titre +
                ", message='" + message + '\'' +
                ", date=" + date +
                ", time=" + time +
                ", type=" + type +
                ", priorite=" + priorite +
                '}';
    }
}

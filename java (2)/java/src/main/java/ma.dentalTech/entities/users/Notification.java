package ma.dentalTech.entities.users;


import java.time.LocalDateTime;

public class Notification {

    private Long id;
    private String message;
    private LocalDateTime date;

    public Notification() {}

    public Notification(Long id, String message, LocalDateTime date) {
        this.id = id;
        this.message = message;
        this.date = date;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }
}

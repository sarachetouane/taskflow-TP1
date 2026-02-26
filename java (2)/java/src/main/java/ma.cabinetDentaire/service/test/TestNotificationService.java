package ma.cabinetDentaire.service.test;

import ma.cabinetDentaire.entities.Notification;
import ma.cabinetDentaire.entities.enums.*;
import ma.cabinetDentaire.service.modules.NotificationService;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public class TestNotificationService {

    public static void main(String[] args) {

        NotificationService notificationService = new NotificationService();


        Notification notification = new Notification();

        notification.setTitre(TitreNotif.RENDEZ_VOUS);
        notification.setMessage("Rappel de rendez-vous demain à 10h");
        notification.setDate(LocalDate.now());
        notification.setTime(LocalTime.now());
        notification.setType(TypeNotif.INFO);
        notification.setPriorite(PrioriteNotif.MOYENNE);

        notificationService.create(notification);
        System.out.println(" Notification créée avec succès");


        List<Notification> notifications = notificationService.findAll();
        System.out.println(" Nombre de notifications : " + notifications.size());


        Notification lastNotif = notifications.get(notifications.size() - 1);
        Long notifId = lastNotif.getId();

        Optional<Notification> notifTrouvee = notificationService.findById(notifId);
        notifTrouvee.ifPresent(n ->
                System.out.println(" Notification trouvée : " + n.getMessage())
        );

        lastNotif.setMessage("Rappel modifié : rendez-vous aujourd’hui à 10h");
        lastNotif.setPriorite(PrioriteNotif.ELEVEE);
        notificationService.update(lastNotif);
        System.out.println(" Notification modifiée");


        notificationService.markAsRead(notifId);
        System.out.println(" Notification marquée comme lue");

        notificationService.deleteById(notifId);
        System.out.println("🗑 Notification supprimée");

        System.out.println(" TEST NOTIFICATION TERMINÉ");
    }
}

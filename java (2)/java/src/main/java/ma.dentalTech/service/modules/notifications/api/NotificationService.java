package ma.dentalTech.service.modules.notifications.api;


import ma.dentalTech.entities.users.Notification;

import java.util.List;

public interface NotificationService {
    void addNotification(Notification notification);

    void deleteNotification(Notification notification);

    void deleteNotificationById(Long id);

    Notification getNotificationById(Long id);

    List<Notification> getAllNotifications();

    void notifyRDV();

    void notifyOrdonnance();

    void notify(String title, String message);
}


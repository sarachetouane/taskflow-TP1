package ma.dentalTech.service.modules.notifications.impl;
import ma.dentalTech.entities.users.Notification;
import ma.dentalTech.repository.modules.notifications.impl.NotificationRepositoryImpl;
import ma.dentalTech.service.modules.notifications.api.NotificationService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class NotificationServiceImpl implements NotificationService {

        private List<Notification> notifications = new ArrayList<>();

        @Override
        public void addNotification(Notification notification) {
            notifications.add(notification);
        }

        @Override
        public void deleteNotification(Notification notification) {
            notifications.remove(notification);
        }

        @Override
        public void deleteNotificationById(Long id) {
            notifications.removeIf(n -> n.getId().equals(id));
        }

        @Override
        public Notification getNotificationById(Long id) {
            return notifications.stream().filter(n -> n.getId().equals(id)).findFirst().orElse(null);
        }

        @Override
        public List<Notification> getAllNotifications() {
            return new ArrayList<>(notifications);
        }

        @Override
        public void notifyRDV() {
            System.out.println("Notification RDV envoyée !");
        }

        @Override
        public void notifyOrdonnance() {
            System.out.println("Notification Ordonnance envoyée !");
        }

        @Override
        public void notify(String title, String message) {
            System.out.println("Notification: " + title + " - " + message);
        }
    }

package ma.dentalTech.repository.modules.notifications.impl;

import ma.dentalTech.entities.users.Notification;
import ma.dentalTech.repository.modules.notifications.api.NotificationRepo;

import java.util.ArrayList;
import java.util.List;

public class NotificationRepositoryImpl implements NotificationRepo {

    private static final List<Notification> notifications = new ArrayList<>();
    private static Long idCounter = 1L;

    @Override
    public List<Notification> findAll() {
        return notifications;
    }

    @Override
    public Notification findById(Long id) {
        for (Notification n : notifications) {
            if (n.getId().equals(id)) {
                return n;
            }
        }
        return null;
    }

    @Override
    public void create(Notification newElement) {
        newElement.setId(idCounter++);
        notifications.add(newElement);
    }

    @Override
    public void update(Notification newValuesElement) {
        for (int i = 0; i < notifications.size(); i++) {
            if (notifications.get(i).getId().equals(newValuesElement.getId())) {
                notifications.set(i, newValuesElement);
                return;
            }
        }
    }

    @Override
    public void delete(Notification notification) {
        notifications.remove(notification);
    }

    @Override
    public void deleteById(Long id) {
        notifications.removeIf(n -> n.getId().equals(id));
    }
}

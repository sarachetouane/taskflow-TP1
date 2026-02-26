package ma.cabinetDentaire.service.modules;


import ma.cabinetDentaire.entities.Notification;
import ma.cabinetDentaire.entities.enums.*;
import ma.cabinetDentaire.repository.modules.Notification.NotificationRepository;
import ma.cabinetDentaire.repository.modules.Notification.NotificationRepositoryImpl;

import java.util.List;
import java.util.Optional;

public class NotificationService {

    private final NotificationRepository notificationRepository;


    public NotificationService() {
        this.notificationRepository = new NotificationRepositoryImpl();
    }



    public List<Notification> findAll() {
        return notificationRepository.findAll();
    }

    public Optional<Notification> findById(Long id) {
        return notificationRepository.findById(id);
    }

    public void create(Notification notification) {


        if (notification.getMessage() == null || notification.getMessage().isBlank()) {
            throw new IllegalArgumentException("Le message de la notification est obligatoire");
        }

        notificationRepository.create(notification);
    }

    public void update(Notification notification) {
        notificationRepository.update(notification);
    }

    public void deleteById(Long id) {
        notificationRepository.deleteById(id);
    }



    public List<Notification> findByType(Long utilisateurId, TypeNotif type) {
        return notificationRepository.findByType(utilisateurId, type);
    }

    public List<Notification> findByTitre(Long utilisateurId, TitreNotif titre) {
        return notificationRepository.findByTitre(utilisateurId, titre);
    }

    public List<Notification> findByPriorite(Long utilisateurId, PrioriteNotif priorite) {
        return notificationRepository.findByPriorite(utilisateurId, priorite);
    }

    public void markAsRead(Long notificationId) {
        notificationRepository.markAsRead(notificationId);
    }
}


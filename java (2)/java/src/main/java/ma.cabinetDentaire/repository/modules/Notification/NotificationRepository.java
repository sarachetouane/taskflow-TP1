package ma.cabinetDentaire.repository.modules.Notification;

import ma.cabinetDentaire.entities.Notification;
import ma.cabinetDentaire.entities.Secretaire;
import ma.cabinetDentaire.entities.enums.TitreNotif;
import ma.cabinetDentaire.entities.enums.TypeNotif;
import ma.cabinetDentaire.entities.enums.PrioriteNotif;
import ma.cabinetDentaire.repository.common.CrudRepository;

import java.util.List;

public interface NotificationRepository extends CrudRepository<Notification, Long> {

    List<Notification> findByType(Long utilisateurId, TypeNotif type);

    List<Notification> findByTitre(Long utilisateurId, TitreNotif titre);

    List<Notification> findByPriorite(Long utilisateurId, PrioriteNotif priorite);

    void markAsRead(Long notificationId);
}

package ma.dentalTech.repository.modules.notifications.api;


import ma.dentalTech.entities.users.Notification;
import ma.dentalTech.repository.common.CrudRepository;

public interface NotificationRepo extends CrudRepository<Notification, Long> {
    // تقدر تزيد methods خاصين بالـ notification من بعد
}

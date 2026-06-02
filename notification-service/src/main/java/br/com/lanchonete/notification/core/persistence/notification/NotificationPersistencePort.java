package br.com.lanchonete.notification.core.persistence.notification;

import br.com.lanchonete.notification.domain.notification.Notification;
import java.util.List;
import java.util.Optional;

public interface NotificationPersistencePort {

    Notification save(Notification notification);

    Optional<Notification> findById(Long id);

    List<Notification> findAll();
}

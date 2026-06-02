package br.com.lanchonete.notification.persistence.repositories;

import br.com.lanchonete.notification.persistence.models.NotificationModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NotificationRepository extends JpaRepository<NotificationModel, Long> {
}

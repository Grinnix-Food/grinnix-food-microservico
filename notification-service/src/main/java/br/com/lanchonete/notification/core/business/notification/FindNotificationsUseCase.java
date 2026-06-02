package br.com.lanchonete.notification.core.business.notification;

import br.com.lanchonete.notification.domain.notification.Notification;
import java.util.List;

public interface FindNotificationsUseCase {

    List<Notification> findAll();
}

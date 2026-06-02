package br.com.lanchonete.notification.core.business.notification;

import br.com.lanchonete.notification.domain.notification.Notification;

public interface FindNotificationByIdUseCase {

    Notification findById(Long id);
}

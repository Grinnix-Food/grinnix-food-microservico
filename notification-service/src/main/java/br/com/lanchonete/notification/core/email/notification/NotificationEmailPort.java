package br.com.lanchonete.notification.core.email.notification;

import br.com.lanchonete.notification.domain.notification.Notification;

public interface NotificationEmailPort {

    void send(Notification notification);
}

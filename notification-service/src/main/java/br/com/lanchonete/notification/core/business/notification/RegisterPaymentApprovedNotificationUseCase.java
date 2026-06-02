package br.com.lanchonete.notification.core.business.notification;

import br.com.lanchonete.notification.domain.notification.Notification;
import br.com.lanchonete.notification.domain.notification.PaymentApprovedEvent;

public interface RegisterPaymentApprovedNotificationUseCase {

    Notification register(PaymentApprovedEvent event);
}

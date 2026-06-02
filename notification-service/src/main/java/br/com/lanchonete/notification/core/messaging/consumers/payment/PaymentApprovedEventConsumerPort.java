package br.com.lanchonete.notification.core.messaging.consumers.payment;

import br.com.lanchonete.notification.domain.notification.PaymentApprovedEvent;

public interface PaymentApprovedEventConsumerPort {

    void consume(PaymentApprovedEvent event);
}

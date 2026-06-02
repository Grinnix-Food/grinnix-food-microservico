package br.com.lanchonete.payment.core.messaging.producers.payment;

import br.com.lanchonete.payment.domain.payment.Payment;

public interface PaymentApprovedEventProducerPort {

    void publish(Payment payment);
}

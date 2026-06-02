package br.com.lanchonete.payment.messaging.producers.adapters;

import br.com.lanchonete.payment.core.messaging.producers.payment.PaymentApprovedEventProducerPort;
import br.com.lanchonete.payment.domain.payment.Payment;
import br.com.lanchonete.payment.messaging.config.RabbitMQConfig;
import br.com.lanchonete.payment.messaging.producers.dtos.PaymentApprovedEvent;
import java.time.OffsetDateTime;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentApprovedRabbitProducerAdapter implements PaymentApprovedEventProducerPort {

    private static final String CORRELATION_HEADER = "X-Correlation-Id";
    private static final String EVENT_TYPE = "PAYMENT_APPROVED";

    private final RabbitTemplate rabbitTemplate;

    @Override
    public void publish(Payment payment) {
        PaymentApprovedEvent event = new PaymentApprovedEvent(
                EVENT_TYPE,
                payment.getCorrelationId(),
                payment.getId(),
                payment.getOrderId(),
                payment.getStatus().name(),
                OffsetDateTime.now()
        );

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.PAYMENT_EVENTS_EXCHANGE,
                RabbitMQConfig.PAYMENT_APPROVED_ROUTING_KEY,
                event,
                message -> {
                    message.getMessageProperties().setHeader(CORRELATION_HEADER, payment.getCorrelationId());
                    return message;
                }
        );

        log.info("[PAYMENT] correlationId={} orderId={} paymentId={} published payment approved event",
                payment.getCorrelationId(),
                payment.getOrderId(),
                payment.getId());
    }
}

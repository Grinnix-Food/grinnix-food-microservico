package br.com.lanchonete.notification.messaging.consumers.adapters;

import br.com.lanchonete.notification.core.messaging.consumers.payment.PaymentApprovedEventConsumerPort;
import br.com.lanchonete.notification.domain.notification.PaymentApprovedEvent;
import br.com.lanchonete.notification.messaging.config.RabbitMQConfig;
import br.com.lanchonete.notification.messaging.consumers.dtos.PaymentApprovedEventMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentApprovedRabbitConsumerAdapter {

    private static final String CORRELATION_HEADER = "X-Correlation-Id";

    private final PaymentApprovedEventConsumerPort paymentApprovedEventConsumerPort;

    @RabbitListener(queues = RabbitMQConfig.PAYMENT_APPROVED_QUEUE)
    public void consume(
            PaymentApprovedEventMessage message,
            @Header(name = CORRELATION_HEADER, required = false) String correlationIdHeader
    ) {
        String correlationId = correlationIdHeader == null || correlationIdHeader.isBlank()
                ? message.correlationId()
                : correlationIdHeader;

        PaymentApprovedEvent event = PaymentApprovedEvent.builder()
                .eventType(message.eventType())
                .correlationId(correlationId)
                .paymentId(message.paymentId())
                .orderId(message.orderId())
                .status(message.status())
                .createdAt(message.createdAt())
                .build();

        log.info("[NOTIFICATION] correlationId={} orderId={} paymentId={} received rabbitmq event",
                event.getCorrelationId(),
                event.getOrderId(),
                event.getPaymentId());

        paymentApprovedEventConsumerPort.consume(event);
    }
}

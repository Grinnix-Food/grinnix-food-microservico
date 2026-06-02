package br.com.lanchonete.payment.messaging.producers.dtos;

import java.time.OffsetDateTime;

public record PaymentApprovedEvent(
        String eventType,
        String correlationId,
        Long paymentId,
        Long orderId,
        String status,
        OffsetDateTime createdAt
) {
}

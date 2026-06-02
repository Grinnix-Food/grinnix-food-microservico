package br.com.lanchonete.notification.messaging.consumers.dtos;

import java.time.OffsetDateTime;

public record PaymentApprovedEventMessage(
        String eventType,
        String correlationId,
        Long paymentId,
        Long orderId,
        String status,
        OffsetDateTime createdAt
) {
}

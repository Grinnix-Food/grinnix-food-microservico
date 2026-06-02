package br.com.lanchonete.notification.httpresources.dtos;

import java.time.OffsetDateTime;

public record NotificationResponse(
        Long id,
        Long orderId,
        Long paymentId,
        String correlationId,
        String email,
        String subject,
        String message,
        String status,
        String errorMessage,
        OffsetDateTime createdAt
) {
}

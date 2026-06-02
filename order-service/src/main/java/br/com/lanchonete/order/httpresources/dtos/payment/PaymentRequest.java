package br.com.lanchonete.order.httpresources.dtos.payment;

import java.math.BigDecimal;

public record PaymentRequest(
        Long orderId,
        BigDecimal amount,
        String correlationId
) {
}

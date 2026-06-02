package br.com.lanchonete.order.core.http.payment;

import java.math.BigDecimal;

public interface PaymentProcessingPort {

    PaymentResult processPayment(Long orderId, BigDecimal amount, String correlationId);

    record PaymentResult(Long paymentId, Long orderId, String status) {
    }
}

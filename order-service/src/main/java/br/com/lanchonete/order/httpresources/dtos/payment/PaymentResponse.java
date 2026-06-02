package br.com.lanchonete.order.httpresources.dtos.payment;

public record PaymentResponse(
        Long paymentId,
        Long orderId,
        String status
) {
}

package br.com.lanchonete.payment.httpresources.dtos;

public record PaymentResponse(
        Long paymentId,
        Long orderId,
        String status
) {
}

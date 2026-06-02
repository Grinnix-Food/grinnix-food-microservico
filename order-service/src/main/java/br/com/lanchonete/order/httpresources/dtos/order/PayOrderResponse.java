package br.com.lanchonete.order.httpresources.dtos.order;

public record PayOrderResponse(
        Long orderId,
        String paymentStatus
) {
}

package br.com.lanchonete.order.httpresources.dtos.order;

import br.com.lanchonete.order.domain.order.OrderStatus;

public record OrderSummaryResponse(
        Long id,
        OrderStatus status
) {
}

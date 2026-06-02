package br.com.lanchonete.order.httpresources.dtos.order;

import br.com.lanchonete.order.domain.order.OrderStatus;
import java.math.BigDecimal;
import java.util.List;

public record OrderResponse(
        Long id,
        OrderStatus status,
        String observation,
        BigDecimal totalAmount,
        String correlationId,
        List<OrderItemResponse> items
) {
}

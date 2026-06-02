package br.com.lanchonete.order.httpresources.dtos.product;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        String name,
        BigDecimal price,
        boolean available
) {
}

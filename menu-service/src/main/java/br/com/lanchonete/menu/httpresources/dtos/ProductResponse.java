package br.com.lanchonete.menu.httpresources.dtos;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        String name,
        BigDecimal price,
        boolean available
) {
}

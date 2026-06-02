package br.com.lanchonete.order.httpresources.dtos.order;

import java.time.OffsetDateTime;
import java.util.List;

public record ErrorResponse(
        int status,
        String message,
        List<String> errors,
        OffsetDateTime timestamp
) {
}

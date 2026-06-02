package br.com.lanchonete.notification.httpresources.dtos;

import java.time.OffsetDateTime;
import java.util.List;

public record ErrorResponse(
        int status,
        String message,
        List<String> errors,
        OffsetDateTime timestamp
) {
}

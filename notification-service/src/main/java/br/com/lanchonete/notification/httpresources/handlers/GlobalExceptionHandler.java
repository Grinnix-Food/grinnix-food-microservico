package br.com.lanchonete.notification.httpresources.handlers;

import br.com.lanchonete.notification.domain.exceptions.notification.InvalidNotificationEventException;
import br.com.lanchonete.notification.domain.exceptions.notification.NotificationNotFoundException;
import br.com.lanchonete.notification.httpresources.dtos.ErrorResponse;
import java.time.OffsetDateTime;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotificationNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotificationNotFound(NotificationNotFoundException exception) {
        return buildResponse(HttpStatus.NOT_FOUND, exception.getMessage(), List.of());
    }

    @ExceptionHandler(InvalidNotificationEventException.class)
    public ResponseEntity<ErrorResponse> handleInvalidNotificationEvent(InvalidNotificationEventException exception) {
        return buildResponse(HttpStatus.BAD_REQUEST, exception.getMessage(), List.of());
    }

    private ResponseEntity<ErrorResponse> buildResponse(
            HttpStatus status,
            String message,
            List<String> errors
    ) {
        ErrorResponse response = new ErrorResponse(
                status.value(),
                message,
                errors,
                OffsetDateTime.now()
        );
        return ResponseEntity.status(status).body(response);
    }
}
